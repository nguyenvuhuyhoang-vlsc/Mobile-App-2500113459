package com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.remote

import com.google.gson.annotations.SerializedName

data class GeminiRequest(
    @SerializedName("contents")
    val contents: List<Content>
) {
    data class Content(
        @SerializedName("parts")
        val parts: List<Part>
    )

    data class Part(
        @SerializedName("text")
        val text: String
    )

    companion object {
        fun createPrompt(medicineName: String, dosage: String): GeminiRequest {
            val promptText = """
                Bạn là một trợ lý y tế an toàn. Hãy giải thích ngắn gọn bằng tiếng Việt về thuốc "$medicineName" (liều dùng: $dosage) theo cấu trúc sau:
                1. Công dụng chính
                2. Cách uống thường gặp
                3. Lưu ý an toàn quan trọng
                Lưu ý: Cuối câu trả lời, hãy ghi rõ khuyến cáo: "Lưu ý: Thông tin chỉ mang tính chất tham khảo, hãy tuân theo chỉ định của bác sĩ hoặc dược sĩ chuyên môn."
            """.trimIndent()

            return GeminiRequest(
                contents = listOf(
                    Content(
                        parts = listOf(Part(text = promptText))
                    )
                )
            )
        }
    }
}

data class GeminiResponse(
    @SerializedName("candidates")
    val candidates: List<Candidate>? = null,
    @SerializedName("error")
    val error: GeminiError? = null
) {
    data class Candidate(
        @SerializedName("content")
        val content: Content? = null
    )

    data class Content(
        @SerializedName("parts")
        val parts: List<Part>? = null
    )

    data class Part(
        @SerializedName("text")
        val text: String? = null
    )

    data class GeminiError(
        @SerializedName("code")
        val code: Int? = null,
        @SerializedName("message")
        val message: String? = null,
        @SerializedName("status")
        val status: String? = null
    )

    fun getExplanationText(): String? {
        return candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
    }
}
