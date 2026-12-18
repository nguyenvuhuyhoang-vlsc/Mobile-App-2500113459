package com.nguyenvuhuyhoang.lab1_helloworld_2500113459

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.AppDatabase
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.Medicine
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.remote.RetrofitClient
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.repository.MedicineRepository
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.databinding.ActivityMainBinding
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.adapter.MedicineAdapter
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.addedit.AddEditMedicineActivity
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.viewmodel.MedicineViewModel
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.viewmodel.MedicineViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: MedicineViewModel by viewModels {
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = MedicineRepository(database.medicineDao(), RetrofitClient.geminiApiService)
        MedicineViewModelFactory(repository)
    }

    private lateinit var adapter: MedicineAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = MedicineAdapter(
            onItemClick = { medicine ->
                val intent = Intent(this, AddEditMedicineActivity::class.java).apply {
                    putExtra(AddEditMedicineActivity.EXTRA_MEDICINE_ID, medicine.id)
                }
                startActivity(intent)
            },
            onToggleTaken = { medicine ->
                viewModel.toggleTaken(medicine)
            },
            onDeleteClick = { medicine ->
                showDeleteConfirmationDialog(medicine)
            }
        )
        binding.rvMedicines.layoutManager = LinearLayoutManager(this)
        binding.rvMedicines.adapter = adapter
    }

    private fun setupListeners() {
        binding.fabAddMedicine.setOnClickListener {
            val intent = Intent(this, AddEditMedicineActivity::class.java)
            startActivity(intent)
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.medicinesState.collect { medicines ->
                    adapter.submitList(medicines)

                    val total = medicines.size
                    val taken = medicines.count { it.isTaken }
                    binding.tvProgressCount.text = "Đã uống $taken/$total"

                    if (medicines.isEmpty()) {
                        binding.tvEmpty.visibility = View.VISIBLE
                        binding.rvMedicines.visibility = View.GONE
                    } else {
                        binding.tvEmpty.visibility = View.GONE
                        binding.rvMedicines.visibility = View.VISIBLE
                    }
                }
            }
        }
    }

    private fun showDeleteConfirmationDialog(medicine: Medicine) {
        AlertDialog.Builder(this)
            .setTitle("Xóa lịch uống thuốc")
            .setMessage("Bạn có chắc chắn muốn xóa thuốc \"${medicine.name}\" khỏi lịch hôm nay?")
            .setPositiveButton("Xóa") { _, _ ->
                viewModel.delete(medicine)
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}
