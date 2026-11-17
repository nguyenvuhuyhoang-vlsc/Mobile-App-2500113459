# Lab 4B: Kotlin Coroutines & Xử lý bất đồng bộ

**Môn học:** Phát triển Ứng dụng Di động Tích hợp AI  
**Trường:** Cao đẳng Văn Lang Sài Gòn (VLSC)  
**Tên dự án:** `lab4b buoi 06`

---

## 📋 Giới thiệu bài học
Lab 4B tập trung tìm hiểu và thực hành xử lý bất đồng bộ trong Android bằng **Kotlin Coroutines**:
1. **Hiểu về Main Thread & ANR (Application Not Responding):** Tác vụ nặng (như `Thread.sleep`) chạy trên luồng chính gây đơ giao diện quá 5 giây sẽ kích hoạt hộp thoại ANR.
2. **Kotlin Coroutines:** Giải pháp bất đồng bộ siêu nhẹ (Lightweight), giúp viết code tuần tự dễ đọc mà không chặn luồng chính.
3. **Dispatchers & CoroutineScope:** 
   - `Dispatchers.IO`: Xử lý tác vụ ngầm (đọc/ghi CSDL, gọi API, tải file).
   - `Dispatchers.Main`: Cập nhật giao diện UI.
   - `lifecycleScope`: Quản lý vòng đời Activity, tự động hủy coroutine khi Activity bị hủy để tránh rò rỉ bộ nhớ (Memory Leak).

---

## 🛠️ Chi tiết các bước thực hiện

### 1. Cấu hình Dependencies (`libs.versions.toml` & `app/build.gradle.kts`)
- **Version Catalog (`gradle/libs.versions.toml`):**
  ```toml
  [versions]
  coroutines = "1.8.0"
  lifecycle = "2.7.0"

  [libraries]
  kotlinx-coroutines-android = { module = "org.jetbrains.kotlinx:kotlinx-coroutines-android", version.ref = "coroutines" }
  androidx-lifecycle-runtime-ktx = { module = "androidx.lifecycle:lifecycle-runtime-ktx", version.ref = "lifecycle" }
  ```
- **App Build Gradle (`app/build.gradle.kts`):**
  ```kotlin
  buildFeatures {
      viewBinding = true
  }

  dependencies {
      implementation(libs.kotlinx.coroutines.android)
      implementation(libs.androidx.lifecycle.runtime.ktx)
  }
  ```

### 2. Thiết kế giao diện (`activity_main.xml`)
Sử dụng `ConstraintLayout` và `ViewBinding` với các thành phần:
- `tvCountdown`: Hiển thị đồng hồ đếm ngược thời gian (60s).
- `progressBar`: Thanh tiến trình (ProgressBar ngang chạy vô định).
- `btnBlockThread`: Nút kiểm chứng lỗi ANR (Chặn Main Thread).
- `btnRunCoroutine`: Nút chạy tác vụ mượt mà bằng Coroutines.
- `tvStatus`: Hiển thị trạng thái hoạt động.

### 3. Lập trình logic (`MainActivity.kt`)
- **Button 1 (Gây lỗi ANR):** Gọi `Thread.sleep(5000)` trực tiếp trên Main Thread khiến `ProgressBar` đứng im và giao diện bị đơ.
- **Button 2 (Coroutines mượt mà):** Sử dụng `lifecycleScope.launch(Dispatchers.IO)` kết hợp hàm `suspend fun doHeavyCalculation()` và `withContext(Dispatchers.Main)` để cập nhật trạng thái, đồng thời chạy đồng hồ đếm ngược `startCountdownTimer()` giúp `ProgressBar` tiếp tục xoay/chạy mượt mà.

---

## 🚀 Hướng dẫn nộp bài (Git Terminal Commands)

Theo yêu cầu chuẩn nghiệm thu (Rubric), thực hiện các lệnh Git sau để nộp bài lên GitHub:

```bash
git add .
git commit -m "feat(lab4b): implement Coroutines and fix ANR, viewBinding config"
git push -u origin main
```
