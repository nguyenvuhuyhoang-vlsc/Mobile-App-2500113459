# 📝 BÀI THI KẾT THÚC HỌC PHẦN / LAB ANDROID

- **Đề tài**: MediRemind AI (2 màn hình, Hướng A — Google Gemini API)
- **Họ và tên sinh viên**: Nguyễn Vũ Huy Hoàng
- **Mã số sinh viên (MSSV)**: 2500113459
- **Link GitHub Public Repository**: [https://github.com/nguyenvuhuyhoang-vlsc/Mobile-App-2500113459](https://github.com/nguyenvuhuyhoang-vlsc/Mobile-App-2500113459)

---

## 📋 Tóm tắt Đáp ứng 6 Yêu cầu Đề thi

1. **Yêu cầu 1 — Kiến trúc MVVM & Giao diện**:
   - Tổ chức 4 lớp tách bạch rõ ràng: `Model` $\rightarrow$ `Repository` $\rightarrow$ `ViewModel` $\rightarrow$ `View`.
   - Giao diện XML phẳng sử dụng `ConstraintLayout`, kết nối bằng `ViewBinding` (không dùng `findViewById`).
   - Cập nhật dữ liệu reactive qua `StateFlow` và hiển thị danh sách qua `RecyclerView` kết hợp `ListAdapter` + `DiffUtil`.

2. **Yêu cầu 2 — Xử lý bất đồng bộ, Room DB & Null Safety**:
   - Tác vụ nặng (Room DB / Network) chạy trên luồng nền bằng Kotlin Coroutines (`Flow`, `Dispatchers.IO`).
   - Lưu trữ cục bộ với Room Database hỗ trợ đầy đủ 4 thao tác CRUD (Thêm, Xem, Sửa, Xóa).
   - Xử lý triệt để Null Safety bằng `?`, `?:` (không dùng ép kiểu `!!`).

3. **Yêu cầu 3 — Kết nối RESTful API (Retrofit 2 + Gson + OkHttp)**:
   - Sử dụng Retrofit 2 + Gson + OkHttp để gọi RESTful API từ Google Gemini.
   - Thể hiện đầy đủ 3 trạng thái giao diện: `Loading` (vòng xoay tải), `Success` (hiện kết quả), `Error` (thông báo tiếng Việt thân thiện, không crash app).
   - Xử lý riêng các mã lỗi: Mất mạng, HTTP 400, HTTP 403, HTTP 429.

4. **Yêu cầu 4 — Tích hợp AI (Hướng A — Google Gemini API)**:
   - Gọi Gemini API (`gemini-2.0-flash` / `gemini-1.5-flash`) qua Retrofit.
   - Bảo mật API Key tuyệt đối: Cất trong file `local.properties`, đọc ra `BuildConfig` và gửi lên server qua header HTTP `x-goog-api-key`.

5. **Yêu cầu 5 — Hồ sơ nộp bài trên GitHub**:
   - `.gitignore` chuẩn Android (chặn `local.properties` và `build/`).
   - Thư mục `screenshots/` chứa ảnh chụp màn hình thực tế (Màn hình chính & Form thêm/sửa).
   - File `README.md` và `ai-disclosure.md` minh bạch công cụ AI và hướng dẫn cài đặt.

6. **Yêu cầu 6 — Kiểm thử, Báo cáo & Demo**:
   - Đã kiểm thử các kịch bản mất mạng, lỗi HTTP và xoay màn hình (xem chi tiết tại `README.md`).
