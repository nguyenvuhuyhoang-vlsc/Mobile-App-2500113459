package vn.edu.vlsc.lab8a.repository

import vn.edu.vlsc.lab8a.api.Content
import vn.edu.vlsc.lab8a.api.GeminiRequest
import vn.edu.vlsc.lab8a.api.Part
import vn.edu.vlsc.lab8a.api.RetrofitClient

class ChatRepository {
    suspend fun sendMessage(apiKey: String, prompt: String): Result<String> {
        return try {
            val request = GeminiRequest(
                contents = listOf(
                    Content(parts = listOf(Part(text = prompt)))
                )
            )
            val response = RetrofitClient.apiService.generateContent(apiKey, request)
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                val text = body.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                if (!text.isNullOrBlank()) {
                    Result.success(text)
                } else {
                    Result.failure(Exception("Không nhận được phản hồi từ Gemini API."))
                }
            } else {
                val errorMsg = response.errorBody()?.string() ?: "Lỗi kết nối API (${response.code()})"
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
