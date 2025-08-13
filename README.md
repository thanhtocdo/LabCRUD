# LabCRUD - Ứng dụng Quản lý Thể loại Sản phẩm

## Mô tả
LabCRUD là một ứng dụng Android được xây dựng bằng Jetpack Compose để quản lý danh sách thể loại sản phẩm với các chức năng CRUD (Create, Read, Update, Delete).

## Thông tin Sinh viên
- **Mã SV**: 2024001
- **Họ và tên**: Nguyễn Văn A
- **Lớp**: CNTT-K62

## Tính năng chính

### 1. Màn hình Trang chủ (Home)
- Hiển thị danh sách thể loại sản phẩm
- Mỗi thể loại bao gồm:
  - ID tự động tăng
  - Tên thể loại
  - Hình ảnh (URL)
  - Trạng thái (Đang kinh doanh/Ngừng kinh doanh)
- Chức năng thêm thể loại mới (FAB)
- Chức năng sửa và xóa thể loại
- Giao diện card đẹp mắt với hình ảnh

### 2. Màn hình Giới thiệu (About)
- Hiển thị thông tin cá nhân sinh viên
- Thông tin ứng dụng
- Giao diện profile đẹp mắt

### 3. Chức năng CRUD
- **Create**: Thêm thể loại mới với dialog form
- **Read**: Hiển thị danh sách thể loại
- **Update**: Sửa thông tin thể loại
- **Delete**: Xóa thể loại với xác nhận

### 4. Navigation
- Bottom navigation bar với 2 tab chính
- Navigation giữa các màn hình
- Màn hình sửa thể loại riêng biệt

## Công nghệ sử dụng

### Frontend
- **Jetpack Compose**: UI framework hiện đại
- **Material Design 3**: Thiết kế giao diện
- **Navigation Compose**: Quản lý navigation

### Backend
- **Room Database**: Local database
- **ViewModel**: Quản lý state và logic
- **Repository Pattern**: Tách biệt data layer
- **Coroutines**: Xử lý bất đồng bộ

### Dependencies chính
- `androidx.room:room-runtime:2.6.1`
- `androidx.navigation:navigation-compose:2.7.6`
- `androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0`
- `io.coil-kt:coil-compose:2.5.0`

## Cấu trúc dự án

```
app/src/main/java/com/example/labcrud/
├── data/
│   ├── AppDatabase.kt          # Room database
│   ├── CategoryDao.kt          # Data access object
│   └── CategoryRepository.kt   # Repository pattern
├── model/
│   └── Category.kt             # Data model
├── navigation/
│   └── AppNavigation.kt        # Navigation setup
├── ui/
│   ├── components/
│   │   └── AddEditCategoryDialog.kt  # Dialog form
│   ├── screens/
│   │   ├── HomeScreen.kt       # Màn hình chính
│   │   ├── AboutScreen.kt      # Màn hình giới thiệu
│   │   └── EditCategoryScreen.kt     # Màn hình sửa
│   └── theme/                  # Theme và styling
├── viewmodel/
│   └── CategoryViewModel.kt    # ViewModel
├── LabCRUDApplication.kt       # Application class
└── MainActivity.kt             # Main activity
```

## Hướng dẫn sử dụng

### 1. Cài đặt
1. Clone dự án về máy
2. Mở bằng Android Studio
3. Sync Gradle và build dự án
4. Chạy trên thiết bị hoặc emulator

### 2. Sử dụng ứng dụng
1. **Xem danh sách**: Màn hình chính hiển thị tất cả thể loại
2. **Thêm mới**: Nhấn FAB (+) để thêm thể loại mới
3. **Sửa**: Nhấn nút sửa (biểu tượng bút chì) trên card
4. **Xóa**: Nhấn nút xóa (biểu tượng thùng rác) trên card
5. **Chuyển màn hình**: Sử dụng bottom navigation

### 3. Dữ liệu mẫu
Ứng dụng tự động tạo dữ liệu mẫu khi khởi chạy lần đầu:
- Điện thoại, Laptop, Máy tính bảng
- Đồng hồ thông minh, Tai nghe, Loa
- Camera, Gaming

## Giao diện

### Màu sắc
- **Primary**: Xanh dương (#2196F3)
- **Accent**: Cam (#FF9800)
- **Success**: Xanh lá (#4CAF50)
- **Error**: Đỏ (#F44336)
- **Background**: Xám nhạt (#F5F5F5)

### Typography
- Sử dụng Material Design 3 typography
- Font sizes: 12sp, 16sp, 18sp, 24sp
- Font weights: Regular, Medium, Bold

## Tính năng nâng cao

### 1. Validation
- Kiểm tra tên thể loại không được để trống
- Validate URL hình ảnh
- Hiển thị thông báo lỗi/thành công

### 2. State Management
- Sử dụng StateFlow để quản lý state
- Auto-clear messages sau 3 giây
- Loading states và error handling

### 3. Image Loading
- Sử dụng Coil để load hình ảnh từ URL
- Placeholder và error states
- Crossfade animation

### 4. Database
- Room database với auto-increment ID
- CRUD operations với coroutines
- Data persistence

## Hướng dẫn phát triển

### 1. Thêm màn hình mới
1. Tạo screen trong `ui/screens/`
2. Thêm route vào `AppNavigation.kt`
3. Cập nhật bottom navigation nếu cần

### 2. Thêm model mới
1. Tạo data class trong `model/`
2. Tạo DAO trong `data/`
3. Cập nhật database schema
4. Tạo repository và viewmodel

### 3. Customize theme
1. Cập nhật `Color.kt`
2. Sửa đổi `Theme.kt`
3. Áp dụng trong các component

## Troubleshooting

### Lỗi thường gặp
1. **Build failed**: Kiểm tra Gradle sync và dependencies
2. **Database error**: Clear app data hoặc uninstall/reinstall
3. **Image không hiển thị**: Kiểm tra internet và URL

### Debug
- Sử dụng Logcat để xem logs
- Kiểm tra database với Database Inspector
- Test navigation với Navigation Editor

## Kết luận

LabCRUD là một ứng dụng hoàn chỉnh với giao diện đẹp mắt và đầy đủ chức năng CRUD. Ứng dụng sử dụng các công nghệ hiện đại của Android và tuân thủ các best practices trong phát triển ứng dụng.

## Liên hệ
- Email: nguyenvana@example.com
- SĐT: 0123456789
