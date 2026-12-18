# MediRemind AI 💊

> **Ứng dụng Quản lý Lịch Uống thuốc Hằng ngày & Tích hợp Google Gemini AI Giải thích Thuốc**

---

## 👨‍💻 Thông tin Sinh viên & Phân công Công việc

- **Họ và tên**: Nguyễn Vũ Huy Hoàng
- **Mã số sinh viên (MSSV)**: 2500113459
- **Phân công nhiệm vụ**:
  - Thiết kế kiến trúc chuẩn **MVVM** (Model - Repository - ViewModel - View).
  - Xây dựng hệ thống lưu trữ **Room Database** với đầy đủ các thao tác CRUD và Coroutines.
  - Tích hợp RESTful API **Retrofit 2 + Gson + OkHttp** kết nối **Google Gemini API** (`gemini-1.5-flash`).
  - Bảo mật API Key qua `local.properties` -> `BuildConfig` -> Header `x-goog-api-key`.
  - Thiết kế giao diện phẳng XML bằng `ConstraintLayout`, `ViewBinding`, `ListAdapter` + `DiffUtil`.

---

## 🚀 Hướng dẫn Cài đặt & Cấu hình API Key

1. **Clone repository**:
   ```bash
   git clone <REPOSITORY_URL>
   ```
2. **Cấu hình Gemini API Key**:
   - Mở file `local.properties` ở thư mục gốc của project (file này đã được chặn bởi `.gitignore`).
   - Thêm dòng khai báo API Key lấy từ [Google AI Studio](https://aistudio.google.com/):
     ```properties
     GEMINI_API_KEY=AIzaSyYourActualGeminiApiKeyHere
     ```
3. **Biên dịch và chạy ứng dụng**:
   - Nhấn **Sync Project with Gradle Files** trong Android Studio.
   - Nhấn **Run** (Shift + F10) để khởi chạy ứng dụng trên thiết bị thật hoặc Emulator.

---

## 📐 Kiến trúc & Công nghệ Sử dụng

- **Architecture**: MVVM Architecture + Clean Code principles.
- **UI & Layout**: XML `ConstraintLayout`, Material Design 3, ViewBinding (tuyệt đối không dùng `findViewById`).
- **List Rendering**: `RecyclerView` + `ListAdapter` + `DiffUtil`.
- **Database Local**: Room Database + Kotlin Coroutines (`Flow`).
- **Network & API**: Retrofit 2 + Gson Converter + OkHttp 3 Logging Interceptor.
- **AI Integration**: Google Gemini REST API (`v1beta/models/gemini-1.5-flash:generateContent`).
- **Reactive UI**: StateFlow & Kotlin Coroutines.
- **Null Safety**: Xử lý triệt để Null Safety bằng `?`, `?:`, không dùng ép kiểu `!!`.

---

## 📱 Màn hình Ứng dụng & Screenshots

| Màn hình 1: Danh sách lịch uống thuốc | Màn hình 2: Thêm/Sửa & Gemini AI |
| :---: | :---: |
| <img src="screenshots/screen1_main.png" width="280"/> | <img src="screenshots/screen2_add_edit_ai.png" width="280"/> |

*(Ảnh màn hình giao diện được lưu trong thư mục `screenshots/`)*

---

## 🧪 Ma trận Báo cáo Kiểm thử (Test Matrix)

| STT | Kịch bản Kiểm thử | Trạng thái | Kết quả & Cách xử lý |
| :--- | :--- | :---: | :--- |
| 1 | Mất kết nối Mạng (Offline) | **ĐẠT** | Dữ liệu lưu trong Room DB giữ nguyên. Bấm AI hiện thông báo: *"Không có kết nối mạng. Vui lòng kiểm tra internet."* |
| 2 | Sai hoặc thiếu API Key (HTTP 403) | **ĐẠT** | Hiển thị thông báo tiếng Việt: *"API Key không hợp lệ hoặc không có quyền truy cập (Forbidden - HTTP 403)."* |
| 3 | Gửi dữ liệu sai (HTTP 400) | **ĐẠT** | Hiển thị thông báo: *"Dữ liệu yêu cầu không hợp lệ (Bad Request - HTTP 400)."* |
| 4 | Vượt quá giới hạn gọi API (HTTP 429) | **ĐẠT** | Hiển thị thông báo: *"Đã vượt quá giới hạn lượt gọi API Gemini (Rate Limit Exceeded - HTTP 429)."* |
| 5 | Xoay màn hình (Ngang / Dọc) | **ĐẠT** | ViewModel & StateFlow duy trì toàn bộ dữ liệu và trạng thái UI mà không bị reset. |
| 6 | Thao tác CRUD (Thêm, Xem, Sửa, Xóa) | **ĐẠT** | Thực hiện thành công cả 4 thao tác, dữ liệu được cập nhật tức thì lên RecyclerView qua DiffUtil. |
| 7 | Từ chối quyền Camera | **N/A** | Không áp dụng (chọn Hướng A - Gemini API). |
