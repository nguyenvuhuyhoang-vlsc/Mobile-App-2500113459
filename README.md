# Lab 6: RESTful API & Retrofit (FakeStoreAPI)

Ứng dụng Android kết nối RESTful API FakeStoreAPI để hiển thị danh sách sản phẩm và chi tiết sản phẩm theo kiến trúc MVVM, sử dụng Retrofit 2, OkHttp Logging Interceptor, Coroutines và Coil.

## 🚀 Tính năng chính
- **Hiển thị danh sách sản phẩm**: Sử dụng `RecyclerView` tối ưu hiệu năng với `ListAdapter` & `DiffUtil`.
- **Xem chi tiết sản phẩm**: Nhấn vào sản phẩm bất kỳ để chuyển sang `DetailActivity`, gọi API `@GET("products/{id}")` hiển thị chi tiết mô tả và đánh giá sản phẩm.
- **Xử lý trạng thái UI**: Hiển thị `ProgressBar` khi tải dữ liệu, hiển thị thông báo lỗi và nút **Thử lại** khi không có kết nối mạng.
- **Ghi log mạng**: Cấu hình `HttpLoggingInterceptor` (Level BODY) giúp gỡ lỗi kết nối HTTP dễ dàng trên Logcat.

## 🛠️ Công nghệ & Thư viện sử dụng
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Networking**: Retrofit 2.11.0, Gson Converter, OkHttp 4.12.0 Logging Interceptor
- **Async & Reactive**: Kotlin Coroutines (`viewModelScope`, `Dispatchers.IO`), LiveData
- **UI Components**: XML Views, ViewBinding, RecyclerView, CardView, Material 3 / AppCompat
- **Image Loading**: Coil 2.7.0

## 📂 Cấu trúc Thư mục Dự án
```text
vn.edu.vlsc.lab6_retrofit_api_2500115586/
├── api/
│   ├── ApiService.kt
│   └── RetrofitClient.kt
├── model/
│   └── Product.kt
├── repository/
│   └── ProductRepository.kt
├── viewmodel/
│   ├── ProductViewModel.kt
│   └── ProductDetailViewModel.kt
├── adapter/
│   └── ProductAdapter.kt
└── ui/
    ├── MainActivity.kt
    └── DetailActivity.kt
```

## 📸 Minh chứng Thực thi (Screenshots)
*(Đặt ảnh chụp màn hình ứng dụng Lab 6 tại đây)*

---
- **Họ tên**: Nguyễn Vũ Huy Hoàng
- **MSSV**: 2500113459
- **Môn học**: Phát triển Ứng dụng Di động Tích hợp AI (VLSC)
