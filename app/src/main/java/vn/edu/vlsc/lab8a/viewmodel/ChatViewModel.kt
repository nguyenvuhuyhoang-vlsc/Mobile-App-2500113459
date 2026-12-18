package vn.edu.vlsc.lab8a.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import vn.edu.vlsc.lab8a.model.ChatMessage
import vn.edu.vlsc.lab8a.repository.ChatRepository

class ChatViewModel : ViewModel() {
    private val repository = ChatRepository()

    private val _messages = MutableLiveData<MutableList<ChatMessage>>(mutableListOf())
    val messages: LiveData<MutableList<ChatMessage>> get() = _messages

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    fun sendMessage(apiKey: String, prompt: String) {
        if (prompt.isBlank()) return
        if (apiKey.isBlank()) {
            _errorMessage.value = "Chưa cấu hình GEMINI_API_KEY trong local.properties!"
            return
        }

        val currentList = _messages.value ?: mutableListOf()
        currentList.add(ChatMessage(text = prompt, isUser = true))
        _messages.value = currentList
        _isLoading.value = true

        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.sendMessage(apiKey, prompt)
            _isLoading.postValue(false)
            result.onSuccess { reply ->
                val list = _messages.value ?: mutableListOf()
                list.add(ChatMessage(text = reply, isUser = false))
                _messages.postValue(list)
            }.onFailure { error ->
                val list = _messages.value ?: mutableListOf()
                list.add(ChatMessage(text = "Lỗi: ${error.localizedMessage ?: "Không thể kết nối"}", isUser = false))
                _messages.postValue(list)
            }
        }
    }
}
