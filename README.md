# Lab 8a – VLSC AI Chatbot (Gemini API Text)

Ứng dụng Android **VLSC AI Chatbot** sử dụng Google Gemini API (`gemini-1.5-flash`), hỗ trợ hỏi đáp văn bản, hiển thị hội thoại trên `RecyclerView` theo kiến trúc MVVM (Model-View-ViewModel) với Coroutines và Retrofit.

## 🚀 Tính năng chính
- **Hỏi đáp thông minh với Gemini API**: Gửi câu hỏi văn bản tới Google Gemini và nhận câu trả lời thời gian thực.
- **Giao diện Chat trực quan**: Sử dụng `RecyclerView` với `ChatAdapter` phân loại bong bóng chat của người dùng (phải) và AI (trái).
- **Tự động cuộn (Auto-scroll)**: Tự động cuộn xuống tin nhắn mới nhất khi có tin nhắn gửi đi hoặc phản hồi từ AI.
- **Kiến trúc MVVM**: Tách biệt rõ ràng giữa Model (`ChatMessage`), Repository, ViewModel (`ChatViewModel`) và View (`MainActivity`).
- **Toàn bộ chuỗi hiển thị lưu trong `strings.xml`**: Hỗ trợ đa ngôn ngữ và chuẩn hóa chuỗi UI.

## 🛠️ Công nghệ & Thư viện sử dụng
- **Language**: Kotlin
- **Architecture**: MVVM + Repository Pattern
- **Networking**: Retrofit 2.11.0, Gson Converter, OkHttp 3 Logging Interceptor
- **Async**: Kotlin Coroutines (`viewModelScope`, `Dispatchers.IO`), LiveData
- **UI**: XML Views, ViewBinding, RecyclerView, Material 3

## ⚙️ Hướng dẫn Cấu hình local.properties
Vì lý do bảo mật, `GEMINI_API_KEY` không được lưu trữ trong mã nguồn công khai. Để chạy ứng dụng, bạn cần thêm API key vào file `local.properties` ở thư mục gốc của dự án:

1. Mở hoặc tạo file `local.properties` tại thư mục gốc (`Mobie-app-main/local.properties`).
2. Thêm dòng sau:
   ```properties
   GEMINI_API_KEY=your_actual_gemini_api_key_here
   ```
3. Lấy API key miễn phí tại [Google AI Studio](https://aistudio.google.com/).

## 📸 Minh chứng Thực thi (Screenshots)
*(Đặt ảnh chụp màn hình ứng dụng chatbot tại đây)*

---
- **Họ tên**: Nguyễn Vũ Huy Hoàng
- **MSSV**: 2500113459
- **Môn học**: Phát triển Ứng dụng Di động Tích hợp AI (VLSC)
