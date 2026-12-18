# Báo cáo Minh bạch Sử dụng AI (AI Disclosure)

**Tên đề tài**: MediRemind AI  
**Sinh viên thực hiện**: Nguyễn Vũ Huy Hoàng (MSSV: 2500113459)  

---

## 1. Danh sách Công cụ AI đã Sử dụng
- **Android Studio AI Assistant / Gemini Code Assist**: Hỗ trợ sinh mã nguồn khởi tạo (boilerplate code) cho Room Database, Retrofit DTOs, và cấu trúc XML layout.

---

## 2. Chi tiết các Phần do AI Gợi ý & Sinh ra
- Khung mã nguồn Entity `Medicine.kt` và giao diện `MedicineDao.kt`.
- Cấu trúc Data Transfer Object (DTO) `GeminiRequest` và `GeminiResponse` theo đúng định dạng JSON của Gemini REST API.
- Bộ khung các file XML Layout `item_medicine.xml`, `activity_main.xml`, và `activity_add_edit_medicine.xml` sử dụng `ConstraintLayout`.

---

## 3. Quá trình Kiểm tra, Tối ưu & Sửa đổi của Sinh viên
- **Xử lý Bảo mật API Key**: AI ban đầu gợi ý truyền key qua query parameter `?key=...`. Sinh viên đã sửa lại bắt buộc lưu key trong `local.properties`, đọc ra `BuildConfig` và gửi qua HTTP Header `x-goog-api-key` để đáp ứng đúng yêu cầu bảo mật của đề bài.
- **Xử lý Lỗi HTTP Status Codes**: Bổ sung chi tiết các kịch bản bắt lỗi HTTP 400 (Bad Request), HTTP 403 (Forbidden/Invalid Key), HTTP 429 (Rate Limit), và mất kết nối mạng (Network Disconnect) để trả về câu thông báo tiếng Việt thân thiện, không gây văng ứng dụng (crash).
- **Tuân thủ Null Safety**: Rà soát toàn bộ dự án, thay thế hoàn toàn các cú pháp ép kiểu ngầm định hoặc toán tử `!!` bằng cách xử lý an toàn như `?`, `?:`, `ifNullOrBlank()`.
- **Tối ưu hóa RecyclerView**: Áp dụng `ListAdapter` + `DiffUtil` thay vì `RecyclerView.Adapter` thông thường với `notifyDataSetChanged()`.

---

## 4. Những Hạn chế Hiện tại của Ứng dụng
- Ứng dụng yêu cầu thiết bị phải có kết nối Internet để gọi API giải thích từ Google Gemini (tuy nhiên danh sách thuốc vẫn xem/sửa/xóa bình thường khi offline).
- Cần có Gemini API Key hợp lệ được khai báo trong file `local.properties` của thiết bị lập trình để tính năng giải thích AI hoạt động live.
