package com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.addedit

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.AppDatabase
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.Medicine
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.remote.RetrofitClient
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.repository.MedicineRepository
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.databinding.ActivityAddEditMedicineBinding
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.state.UiState
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.viewmodel.MedicineViewModel
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.viewmodel.MedicineViewModelFactory
import kotlinx.coroutines.launch

class AddEditMedicineActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_MEDICINE_ID = "extra_medicine_id"
    }

    private lateinit var binding: ActivityAddEditMedicineBinding

    private val viewModel: MedicineViewModel by viewModels {
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = MedicineRepository(database.medicineDao(), RetrofitClient.geminiApiService)
        MedicineViewModelFactory(repository)
    }

    private var currentMedicineId: Int = -1
    private var currentMedicine: Medicine? = null
    private var latestAiExplanation: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditMedicineBinding.inflate(layoutInflater)
        setContentView(binding.root)

        currentMedicineId = intent.getIntExtra(EXTRA_MEDICINE_ID, -1)

        setupFormMode()
        setupListeners()
        observeAiState()
    }

    private fun setupFormMode() {
        if (currentMedicineId != -1) {
            binding.tvFormTitle.text = "Chỉnh sửa thông tin thuốc"
            binding.btnDelete.visibility = View.VISIBLE
            loadMedicineDetails(currentMedicineId)
        } else {
            binding.tvFormTitle.text = "Thêm lịch uống thuốc mới"
            binding.btnDelete.visibility = View.GONE
        }
    }

    private fun loadMedicineDetails(id: Int) {
        lifecycleScope.launch {
            val medicine = viewModel.getMedicineById(id)
            if (medicine != null) {
                currentMedicine = medicine
                binding.etMedicineName.setText(medicine.name)
                binding.etDosage.setText(medicine.dosage)
                binding.etTime.setText(medicine.time)
                binding.etNote.setText(medicine.note ?: "")

                latestAiExplanation = medicine.aiExplanation
                if (!latestAiExplanation.isNullOrBlank()) {
                    binding.cardAiResult.visibility = View.VISIBLE
                    binding.tvAiResult.text = latestAiExplanation
                }
            }
        }
    }

    private fun setupListeners() {
        binding.btnExplainAi.setOnClickListener {
            val name = binding.etMedicineName.text.toString().trim()
            val dosage = binding.etDosage.text.toString().trim()

            if (name.isEmpty()) {
                binding.tilName.error = "Vui lòng nhập tên thuốc"
                return@setOnClickListener
            } else {
                binding.tilName.error = null
            }

            if (dosage.isEmpty()) {
                binding.tilDosage.error = "Vui lòng nhập liều dùng"
                return@setOnClickListener
            } else {
                binding.tilDosage.error = null
            }

            viewModel.fetchAiExplanation(name, dosage)
        }

        binding.btnSave.setOnClickListener {
            saveMedicine()
        }

        binding.btnDelete.setOnClickListener {
            currentMedicine?.let { medicine ->
                showDeleteConfirmationDialog(medicine)
            }
        }
    }

    private fun observeAiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.aiState.collect { state ->
                    when (state) {
                        is UiState.Idle -> {
                            binding.pbAiLoading.visibility = View.GONE
                            binding.btnExplainAi.isEnabled = true
                        }
                        is UiState.Loading -> {
                            binding.pbAiLoading.visibility = View.VISIBLE
                            binding.btnExplainAi.isEnabled = false
                            binding.cardAiResult.visibility = View.GONE
                        }
                        is UiState.Success -> {
                            binding.pbAiLoading.visibility = View.GONE
                            binding.btnExplainAi.isEnabled = true
                            binding.cardAiResult.visibility = View.VISIBLE
                            binding.tvAiHeader.text = "🤖 Kết quả giải thích từ Gemini AI:"
                            binding.tvAiResult.text = state.data
                            latestAiExplanation = state.data
                            Toast.makeText(this@AddEditMedicineActivity, "Lấy lời giải thích AI thành công!", Toast.LENGTH_SHORT).show()
                        }
                        is UiState.Error -> {
                            binding.pbAiLoading.visibility = View.GONE
                            binding.btnExplainAi.isEnabled = true
                            binding.cardAiResult.visibility = View.VISIBLE
                            binding.tvAiHeader.text = "⚠️ Thông báo lỗi AI:"
                            binding.tvAiResult.text = state.message
                            Toast.makeText(this@AddEditMedicineActivity, state.message, Toast.LENGTH_LONG).show()
                        }
                    }
                }
            }
        }
    }

    private fun saveMedicine() {
        val name = binding.etMedicineName.text.toString().trim()
        val dosage = binding.etDosage.text.toString().trim()
        val time = binding.etTime.text.toString().trim()
        val note = binding.etNote.text.toString().trim().ifEmpty { null }

        var hasError = false

        if (name.isEmpty()) {
            binding.tilName.error = "Tên thuốc không được để trống"
            hasError = true
        } else {
            binding.tilName.error = null
        }

        if (dosage.isEmpty()) {
            binding.tilDosage.error = "Liều dùng không được để trống"
            hasError = true
        } else {
            binding.tilDosage.error = null
        }

        if (time.isEmpty()) {
            binding.tilTime.error = "Thời gian không được để trống"
            hasError = true
        } else {
            binding.tilTime.error = null
        }

        if (hasError) return

        if (currentMedicineId != -1 && currentMedicine != null) {
            val updatedMedicine = currentMedicine!!.copy(
                name = name,
                dosage = dosage,
                time = time,
                note = note,
                aiExplanation = latestAiExplanation
            )
            viewModel.update(updatedMedicine)
            Toast.makeText(this, "Cập nhật thông tin thuốc thành công!", Toast.LENGTH_SHORT).show()
        } else {
            val newMedicine = Medicine(
                name = name,
                dosage = dosage,
                time = time,
                note = note,
                aiExplanation = latestAiExplanation,
                isTaken = false
            )
            viewModel.insert(newMedicine)
            Toast.makeText(this, "Thêm lịch uống thuốc thành công!", Toast.LENGTH_SHORT).show()
        }

        viewModel.resetAiState()
        finish()
    }

    private fun showDeleteConfirmationDialog(medicine: Medicine) {
        AlertDialog.Builder(this)
            .setTitle("Xóa thuốc")
            .setMessage("Bạn có chắc chắn muốn xóa thuốc \"${medicine.name}\"?")
            .setPositiveButton("Xóa") { _, _ ->
                viewModel.delete(medicine)
                Toast.makeText(this, "Đã xóa thuốc!", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}
