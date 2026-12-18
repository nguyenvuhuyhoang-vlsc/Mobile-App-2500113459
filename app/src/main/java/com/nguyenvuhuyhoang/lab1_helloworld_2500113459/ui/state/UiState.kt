package com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.state

sealed class UiState<out T> {
    object Idle : UiState<Nothing>()
    object Loading : UiState<Nothing>()
    data class Success<out T>(val data: T) : UiState<T>()
    data class Error(val message: String, val errorCode: Int? = null) : UiState<Nothing>()
}
