# 📚 Hệ thống Quản lý Thư viện (Library Management System)

## 📋 Giới thiệu

**Hệ thống Quản lý Thư viện** là một ứng dụng Java Desktop được xây dựng với **Java Swing** và kiến trúc **MVC kết hợp Repository Pattern**. Dự án quản lý các hoạt động chính của thư viện bao gồm: quản lý sách, tác giả, thể loại, nhà xuất bản, độc giả, nhân viên, lập phiếu mượn/trả sách và thống kê.

Dự án được phát triển bằng **Java 17**, sử dụng **JDBC** để kết nối cơ sở dữ liệu **MySQL (XAMPP)** và **Maven** làm công cụ quản lý dependencies.

---

## 🎯 Tính năng chính

### 1. Quản lý Sách

- Thêm, sửa, xóa sách
- Tìm kiếm sách theo mã hoặc tên
- Quản lý số lượng tồn kho

### 2. Quản lý Thể loại

- Thêm, sửa, xóa thể loại sách
- Mô tả chi tiết cho từng thể loại

### 3. Quản lý Tác giả

- Thêm, sửa, xóa tác giả
- Lưu thông tin quốc tịch

### 4. Quản lý Nhà xuất bản

- Thêm, sửa, xóa nhà xuất bản
- Thông tin địa chỉ, số điện thoại

### 5. Quản lý Độc giả

- Thêm, sửa, xóa độc giả
- Thông tin cá nhân: mã, họ tên, email, SĐT

### 6. Quản lý Mượn/Trả sách

- **Mượn sách**: Giảm số lượng sách trong kho, tự động tính hạn trả (7 ngày)
- **Trả sách**: Tính tiền phạt quá hạn (5.000 VNĐ/ngày)
- Xem danh sách tất cả phiếu mượn/trả

### 7. Thống kê

- Tổng số sách
- Sách có sẵn / hết hàng
- Số phiếu đang mượn / đã trả / quá hạn
- Tổng số độc giả

### 8. Xác thực & Phân quyền

- Đăng nhập / Đăng ký tài khoản
- Phân vai trò: ADMIN, LIBRARIAN, READER

---

## 🏗️ Kiến trúc dự án

Dự án tổ chức theo mô hình **MVC + Repository Pattern + Singleton**:

```
myapp/
└── library/
    ├── Main.java                   # Điểm khởi chạy ứng dụng
    ├── constant/
    │   └── AppConstants.java       # Hằng số (DB URL, title...)
    ├── controller/
    │   └── BookController.java     # Điều phối giữa view và service
    ├── database/
    │   └── DatabaseConnection.java # Singleton kết nối DB
    ├── exception/
    │   └── ValidationException.java # Custom exception
    ├── model/
    │   ├── Person.java             # Abstract class (id, name, phone, email)
    │   ├── Book.java               # Entity sách
    │   ├── Reader.java             # Độc giả (kế thừa Person)
    │   ├── Employee.java           # Nhân viên (kế thừa Person)
    │   ├── Author.java             # Tác giả
    │   ├── Category.java           # Thể loại sách
    │   ├── Publisher.java          # Nhà xuất bản
    │   ├── BorrowTicket.java       # Phiếu mượn/trả
    │   └── User.java               # Người dùng hệ thống
    ├── repository/
    │   ├── CrudRepository.java     # Interface CRUD generic
    │   ├── BookRepository.java
    │   ├── AuthorRepository.java
    │   ├── CategoryRepository.java
    │   ├── PublisherRepository.java
    │   ├── ReaderRepository.java
    │   ├── EmployeeRepository.java
    │   ├── BorrowTicketRepository.java
    │   └── UserRepository.java
    ├── service/
    │   ├── AuthService.java        # Xác thực
    │   ├── BookService.java
    │   ├── LibraryService.java     # Nghiệp vụ chính về sách
    │   ├── AuthorService.java
    │   ├── CategoryService.java
    │   ├── PublisherService.java
    │   ├── ReaderService.java
    │   ├── EmployeeService.java
    │   ├── BorrowService.java      # Nghiệp vụ mượn/trả
    │   └── StatisticsService.java  # Thống kê
    ├── util/
    │   └── DemoDataInitializer.java # Khởi tạo dữ liệu mẫu
    ├── validator/
    │   └── ValidationUtil.java     # Kiểm tra dữ liệu đầu vào
    └── view/
        ├── LoginFrame.java         # Giao diện đăng nhập
        ├── RegisterDialog.java     # Giao diện đăng ký
        └── MainFrame.java          # Giao diện chính (tabbed pane)
```

### Nguyên lý thiết kế

| Nguyên lý | Áp dụng |
|-----------|---------|
| **MVC** | Tách biệt `view` (Swing), `controller`, `service` |
| **Repository Pattern** | Cô lập truy vấn dữ liệu JDBC khỏi service |
| **Singleton** | `DatabaseConnection` — một kết nối duy nhất |
| **Abstract Class** | `Person` là lớp trừu tượng, `Reader` và `Employee` kế thừa |
| **Interface Generic** | `CrudRepository<T, ID>` định nghĩa CRUD chung |
| **Encapsulation** | Getter/Setter trên mọi entity |
| **Polymorphism** | Các repository implement `CrudRepository` |

---

## 💻 Công nghệ sử dụng

| Công nghệ | Phiên bản |
|-----------|-----------|
| Java | 17 |
| Java Swing (GUI) | - |
| JDBC | - |
| MySQL (XAMPP) | 8.x |
| Maven | 3.6+ |
| Database Connection Pool | JDBC DriverManager |

---

## 🚀 Hướng dẫn cài đặt và chạy

### 1. Yêu cầu hệ thống

- **JDK 17+** ([Tải tại đây](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html))
- **Maven 3.6+** ([Tải tại đây](https://maven.apache.org/download.cgi))
- **XAMPP 8.x** ([Tải tại đây](https://www.apachefriends.org/download.html)) — bao gồm Apache + MySQL + phpMyAdmin

### 2. Cài đặt XAMPP và tạo Database

**Bước 1:** Tải và cài đặt XAMPP từ [https://www.apachefriends.org/](https://www.apachefriends.org/)

**Bước 2:** Mở XAMPP Control Panel, Start **Apache** và **MySQL**

**Bước 3:** Mở phpMyAdmin tại [http://localhost/phpmyadmin](http://localhost/phpmyadmin)

**Bước 4:** Tạo database mới:

- Click vào **New** ở sidebar
- Nhập tên database: `library_db`
- Chọn **utf8_general_ci**
- Click **Create**

**Bước 5:** Import dữ liệu mẫu:

- Chọn database `library_db`
- Click tab **Import**
- Click **Choose File** và chọn file `docs/database/library_schema.sql`
- Click **Go**

> **Kiểm tra**: Sau khi import, bạn sẽ thấy các bảng: roles, users, authors, publishers, book_categories, books, readers, employees, borrow_tickets, borrow_details đã có dữ liệu mẫu.

### 3. Clone và Build dự án

```bash
# Clone repository
git clone <repository-url>
cd BTL_QuanLyThuVien

# Build dự án với Maven
mvn clean compile
```

### 4. Chạy ứng dụng

```bash
# Sử dụng Maven exec plugin
mvn exec:java -Dexec.mainClass="com.example.myapp.library.Main"
```

Hoặc chạy trực tiếp từ file `Main.java` trong IDE (IntelliJ IDEA, Eclipse, VS Code).

### 5. Tài khoản đăng nhập mẫu

| Tài khoản | Mật khẩu | Vai trò | Mô tả |
|-----------|----------|---------|-------|
| `admin` | `123456` | ADMIN | Quản trị hệ thống |
| `librarian1` | `123456` | LIBRARIAN | Thủ thư |
| `librarian2` | `123456` | LIBRARIAN | Thủ thư |
| `readeruser` | `123456` | READER | Độc giả |

---

## 🔧 Cấu hình kết nối Database

Nếu bạn cần thay đổi cấu hình database (khác password, port, ...), sửa file:

### File: `src/main/java/com/example/myapp/library/constant/AppConstants.java`

```java
public static final String DB_URL = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=UTC";
public static final String DB_USER = "root";
public static final String DB_PASSWORD = "";
```

> **Lưu ý với XAMPP**:
>
> - Mặc định user là `root`, password để trống
> - MySQL chạy ở cổng `3306`
> - Nếu bạn đặt password cho MySQL, cập nhật vào `DB_PASSWORD`

---

## 📊 Cấu trúc Database

### Các bảng chính

| Bảng | Mô tả |
|------|-------|
| `roles` | Vai trò người dùng (ADMIN, LIBRARIAN, READER) |
| `users` | Tài khoản đăng nhập |
| `books` | Thông tin sách |
| `authors` | Tác giả |
| `publishers` | Nhà xuất bản |
| `book_categories` | Thể loại sách |
| `readers` | Độc giả |
| `employees` | Nhân viên thư viện |
| `borrow_tickets` | Phiếu mượn/trả sách |
| `borrow_details` | Chi tiết sách trong phiếu mượn |

---

## 🧪 Kiểm thử

```bash
# Chạy unit tests
mvn test
```

---

## 📁 Cấu trúc thư mục docs

```
docs/
├── architecture/
│   └── step1-architecture.md    # Tài liệu kiến trúc
├── database/
│   └── library_schema.sql       # Script tạo CSDL + dữ liệu mẫu
└── BaoCaoDoAn.docx              # Báo cáo đồ án (cho Giảng viên)
```

---

## 👨‍💻 Tác giả

- **Sinh viên thực hiện:** [Tên sinh viên]
- **Mã số sinh viên:** [MSSV]
- **Giảng viên hướng dẫn:** [Tên giảng viên]
- **Môn học:** Lập trình hướng đối tượng (OOP)
- **Học kỳ:** [Học kỳ] - Năm học [Năm học]

---

## 📝 Giấy phép

Dự án này được tạo ra với mục đích học tập, thuộc khuôn khổ đồ án môn học Lập trình hướng đối tượng.
