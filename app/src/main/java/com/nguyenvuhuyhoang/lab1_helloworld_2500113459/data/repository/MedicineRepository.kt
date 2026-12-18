package com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.repository

import com.google.gson.Gson
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.BuildConfig
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.Medicine
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local.MedicineDao
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.remote.GeminiApiService
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.remote.GeminiRequest
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.remote.GeminiResponse
import com.nguyenvuhuyhoang.lab1_helloworld_2500113459.ui.state.UiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.Response
import java.io.IOException
import java.net.UnknownHostException

class MedicineRepository(
    private val medicineDao: MedicineDao,
    private val apiService: GeminiApiService
) {
    val allMedicines: Flow<List<Medicine>> = medicineDao.getAllMedicines()

    suspend fun getMedicineById(id: Int): Medicine? {
        return medicineDao.getMedicineById(id)
    }

    suspend fun insertMedicine(medicine: Medicine): Long {
        return medicineDao.insertMedicine(medicine)
    }

    suspend fun updateMedicine(medicine: Medicine) {
        medicineDao.updateMedicine(medicine)
    }

    suspend fun deleteMedicine(medicine: Medicine) {
        medicineDao.deleteMedicine(medicine)
    }

    suspend fun deleteMedicineById(id: Int) {
        medicineDao.deleteMedicineById(id)
    }

    fun getAiExplanation(medicineName: String, dosage: String): Flow<UiState<String>> = flow {
        emit(UiState.Loading)
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "YOUR_GEMINI_API_KEY_HERE" || apiKey == "AIzaSyYourActualApiKeyHere") {
            emit(UiState.Error("Chưa nhập API Key Gemini thật vào local.properties (Key hiện tại là ví dụ mẫu).", 403))
            return@flow
        }

        val candidateModels = listOf("gemini-2.0-flash", "gemini-1.5-flash-latest", "gemini-2.5-flash", "gemini-1.5-flash")
        var lastResponse: Response<GeminiResponse>? = null
        var lastErrorBodyStr: String? = null

        try {
            val request = GeminiRequest.createPrompt(medicineName, dosage)

            for (model in candidateModels) {
                val response = apiService.generateContent(model = model, apiKey = apiKey, request = request)
                lastResponse = response

                if (response.isSuccessful) {
                    val body = response.body()
                    val text = body?.getExplanationText()
                    if (!text.isNullOrBlank()) {
                        emit(UiState.Success(text))
                        return@flow
                    }
                } else {
                    lastErrorBodyStr = response.errorBody()?.string()
                    // If not 404 (model not found), don't try other models for authorization/quota errors
                    if (response.code() != 404) {
                        break
                    }
                }
            }

            // Handle errors if all candidate models failed
            val code = lastResponse?.code() ?: 500
            var serverMessage: String? = null
            if (!lastErrorBodyStr.isNullOrBlank()) {
                try {
                    val errorResponse = Gson().fromJson(lastErrorBodyStr, GeminiResponse::class.java)
                    serverMessage = errorResponse?.error?.message
                } catch (_: Exception) {}
            }

            val errorMessage = when (code) {
                400 -> "API Key hoặc dữ liệu không hợp lệ (HTTP 400 Bad Request).\n${serverMessage ?: "Vui lòng kiểm tra lại GEMINI_API_KEY trong local.properties."}"
                403 -> "API Key không hợp lệ hoặc không có quyền truy cập (Forbidden - HTTP 403).\n${serverMessage ?: ""}"
                404 -> "Model AI không khả dụng cho API Key của bạn (HTTP 404 Not Found).\n${serverMessage ?: ""}"
                429 -> "Đã vượt quá giới hạn lượt gọi API Gemini (Rate Limit Exceeded - HTTP 429)."
                else -> "Lỗi phản hồi từ hệ thống AI (Mã lỗi: HTTP $code). ${serverMessage ?: ""}"
            }
            emit(UiState.Error(errorMessage, code))

        } catch (e: UnknownHostException) {
            emit(UiState.Error("Không có kết nối mạng. Vui lòng kiểm tra internet."))
        } catch (e: IOException) {
            emit(UiState.Error("Lỗi kết nối mạng. Vui lòng kiểm tra lại kết nối."))
        } catch (e: Exception) {
            emit(UiState.Error("Đã xảy ra lỗi không xác định: ${e.localizedMessage ?: "Unknown Error"}"))
        }
    }.flowOn(Dispatchers.IO)
}
