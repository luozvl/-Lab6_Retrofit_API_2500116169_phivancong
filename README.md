# Lab 06 - Kết nối RESTful API với Retrofit & Kiến trúc MVVM

## Thông tin sinh viên

- **Họ và tên:** Phí Văn Công
- **MSSV:** 2500116169
- **Lớp / Trường:** Cao đẳng Văn Lang Sài Gòn (VLSC)
- **Môn học:** Phát triển Ứng dụng Di động Tích hợp AI
- **Package:** `vn.edu.vlsc.lab6`

## Chức năng đã hoàn thành

### 1. Chức năng API & JSON
- Kết nối FakeStoreAPI (`https://fakestoreapi.com/`) bằng Retrofit 2.11.0, Gson Converter và OkHttp Logging Interceptor.
- Gọi endpoint `@GET("products")` lấy danh sách sản phẩm và `@GET("products/{id}")` (sử dụng `@Path("id")`) lấy chi tiết sản phẩm.
- Tải và hiển thị hình ảnh bất đồng bộ qua thư viện Coil 2.7.0.

### 2. Kiến trúc MVVM & Coroutines
- Tách tầng rõ ràng: `ApiService`, `ProductRepository`, `ProductViewModel`, `ProductAdapter` (`ListAdapter` + `DiffUtil`), `MainActivity` và `DetailActivity`.
- Sử dụng `suspend` function kết hợp `viewModelScope` và `withContext(Dispatchers.IO)` giúp gọi mạng an toàn, không gây đơ giao diện (ANR).

### 3. Xử lý trạng thái giao diện (UI State)
- Hiển thị `ProgressBar` khi đang tải dữ liệu.
- Bắt ngoại lệ `try-catch` khi mất kết nối mạng, hiển thị thông báo lỗi qua `TextView` và hỗ trợ tải lại bằng nút **Thử lại**.

## Minh chứng chạy ứng dụng

| Danh sách sản phẩm (`MainActivity`) | Chi tiết sản phẩm (`DetailActivity`) |
| :---: | :---: |
| ![Danh sách sản phẩm](screenshots/1_product_list.png) | ![Chi tiết sản phẩm](screenshots/2_product_detail.png) |

| Xử lý lỗi mất kết nối mạng | Logcat kiểm tra gói tin `OkHttp` |
| :---: | :---: |
| ![Lỗi mất mạng](screenshots/3_network_error.png) | ![Logcat OkHttp](screenshots/4_logcat_okhttp.png) |
