package com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.Medicine
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.databinding.ItemMedicineBinding

class MedicineAdapter(
    private val onItemClick: (Medicine) -> Unit,
    private val onToggleTaken: (Medicine) -> Unit,
    private val onDeleteClick: (Medicine) -> Unit
) : ListAdapter<Medicine, MedicineAdapter.MedicineViewHolder>(MedicineDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicineViewHolder {
        val binding = ItemMedicineBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MedicineViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MedicineViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MedicineViewHolder(
        private val binding: ItemMedicineBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(medicine: Medicine) {
            binding.tvMedicineName.text = medicine.name
            binding.tvDosage.text = "Liều dùng: ${medicine.dosage}"
            binding.tvTime.text = "Lịch uống: ${medicine.time}"

            // Strikethrough text if medicine is taken
            if (medicine.isTaken) {
                binding.tvMedicineName.paintFlags = binding.tvMedicineName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.tvMedicineName.paintFlags = binding.tvMedicineName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            // CheckBox state without triggering listener repeatedly
            binding.cbTaken.setOnCheckedChangeListener(null)
            binding.cbTaken.isChecked = medicine.isTaken
            binding.cbTaken.setOnCheckedChangeListener { _, _ ->
                onToggleTaken(medicine)
            }

            // AI badge visibility
            if (!medicine.aiExplanation.isNullOrBlank()) {
                binding.tvAiBadge.visibility = View.VISIBLE
            } else {
                binding.tvAiBadge.visibility = View.GONE
            }

            binding.root.setOnClickListener {
                onItemClick(medicine)
            }

            binding.btnEdit.setOnClickListener {
                onItemClick(medicine)
            }

            binding.btnDelete.setOnClickListener {
                onDeleteClick(medicine)
            }
        }
    }

    class MedicineDiffCallback : DiffUtil.ItemCallback<Medicine>() {
        override fun areItemsTheSame(oldItem: Medicine, newItem: Medicine): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Medicine, newItem: Medicine): Boolean {
            return oldItem == newItem
        }
    }
}
