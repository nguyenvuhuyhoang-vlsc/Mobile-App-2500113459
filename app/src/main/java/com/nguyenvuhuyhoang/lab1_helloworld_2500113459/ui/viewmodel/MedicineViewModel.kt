package com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.Medicine
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.repository.MedicineRepository
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MedicineViewModel(
    private val repository: MedicineRepository
) : ViewModel() {

    val medicinesState: StateFlow<List<Medicine>> = repository.allMedicines
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _aiState = MutableStateFlow<UiState<String>>(UiState.Idle)
    val aiState: StateFlow<UiState<String>> = _aiState.asStateFlow()

    fun insert(medicine: Medicine) {
        viewModelScope.launch {
            repository.insertMedicine(medicine)
        }
    }

    fun update(medicine: Medicine) {
        viewModelScope.launch {
            repository.updateMedicine(medicine)
        }
    }

    fun toggleTaken(medicine: Medicine) {
        viewModelScope.launch {
            repository.updateMedicine(medicine.copy(isTaken = !medicine.isTaken))
        }
    }

    fun delete(medicine: Medicine) {
        viewModelScope.launch {
            repository.deleteMedicine(medicine)
        }
    }

    suspend fun getMedicineById(id: Int): Medicine? {
        return repository.getMedicineById(id)
    }

    fun fetchAiExplanation(medicineName: String, dosage: String) {
        viewModelScope.launch {
            repository.getAiExplanation(medicineName, dosage).collect { state ->
                _aiState.value = state
            }
        }
    }

    fun resetAiState() {
        _aiState.value = UiState.Idle
    }
}
