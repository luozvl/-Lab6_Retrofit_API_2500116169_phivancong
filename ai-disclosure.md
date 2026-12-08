# Khai báo sử dụng AI (AI Disclosure) - Lab 06

- **Sinh viên thực hiện:** Phí Văn Công
- **MSSV:** 2500116169
- **Công cụ AI sử dụng:** Google Gemini

## Mục đích sử dụng & Danh sách câu lệnh (Prompts) đã dùng

1. **Cấu hình Gradle Version Catalog & Thư viện:**
   - **Nội dung trao đổi:** Khắc phục lỗi `Unresolved reference` trong `build.gradle.kts` khi khai báo các thư viện Retrofit, Gson, OkHttp Logging, Coroutines, Lifecycle ViewModel và Coil trong `gradle/libs.versions.toml`.

2. **Xử lý lỗi cú pháp & Kiến trúc MVVM:**
   - **Nội dung trao đổi:** Sửa lỗi cú pháp lambda `.apply` trong `RetrofitClient.kt`, đồng bộ đường dẫn `import` giữa các package `api`, `model`, `repository`, `viewmodel`, `ui` và sửa lỗi kế thừa `AppCompatActivity()` trong `MainActivity.kt`.

3. **Gỡ lỗi Logcat & Xử lý ngoại lệ mạng:**
   - **Nội dung trao đổi:** Hướng dẫn lọc Logcat bằng từ khóa `package:mine OkHttp` và kiểm thử tình huống ngắt Internet trên Emulator (`UnknownHostException`) để đảm bảo ứng dụng không bị crash.

4. **Mở rộng chức năng chi tiết sản phẩm (`DetailActivity`):**
   - **Prompt:** *"Bổ sung màn hình chi tiết sản phẩm (DetailActivity): khi bấm vào một sản phẩm trong RecyclerView, truyền product.id sang DetailActivity và gọi endpoint @GET("products/{id}") (sử dụng annotation @Path("id")) để hiển thị thêm mô tả chi tiết (description) và đánh giá (rating) của sản phẩm đó."*
   - **Kết quả áp dụng:** Cập nhật data class `Product` (bổ sung `description` và `Rating`), thêm endpoint `@GET("products/{id}")` trong `ApiService`, bổ sung `fetchProductDetail` trong `ProductRepository`, `loadProductDetail` trong `ProductViewModel`, tạo giao diện `activity_detail.xml` và đăng ký `DetailActivity` trong `AndroidManifest.xml`.
