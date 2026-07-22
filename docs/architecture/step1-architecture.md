# Bước 1 - Thiết kế toàn bộ kiến trúc dự án

## Mục tiêu
Dự án được tổ chức theo mô hình MVC kết hợp với Repository Pattern, Singleton cho kết nối CSDL và OOP chuẩn. Mục tiêu là tách riêng giữa giao diện, nghiệp vụ, truy vấn dữ liệu và xử lý lỗi để dễ mở rộng cho các bước sau.

## Lý do thiết kế
- MVC giúp tách `view` (giao diện Swing) khỏi `controller` và `service`, nên thay đổi giao diện không ảnh hưởng trực tiếp đến logic nghiệp vụ.
- Repository Pattern giúp cô lập truy vấn dữ liệu khỏi service, thuận tiện cho việc thay đổi MySQL hoặc nâng cấp sau này.
- Singleton cho `DatabaseConnection` đảm bảo chỉ có một kết nối chung cho toàn bộ ứng dụng.
- Interface và lớp trừu tượng giúp áp dụng Encapsulation, Inheritance, Polymorphism và Abstraction đúng theo yêu cầu học phần OOP.

## Cấu trúc package đề xuất
- `model`: các entity như Book, Reader, BorrowTicket, User...
- `view`: các lớp JFrame/JPanel giao diện Swing
- `controller`: điều phối giữa view và service
- `service`: logic nghiệp vụ như borrow, return, statistics
- `repository`: truy vấn dữ liệu bằng JDBC
- `database`: lớp kết nối Singleton
- `util`: helper, date, formatter
- `exception`: custom exception
- `validator`: kiểm tra dữ liệu đầu vào
- `constant`: hằng số chung
- `Main`: điểm khởi chạy ứng dụng

## Kiến trúc triển khai ban đầu
- `Main` khởi chạy giao diện đăng nhập.
- `LoginController` sẽ gọi `UserService` để xác thực tài khoản.
- `BookController` điều phối việc thêm/sửa/xóa/tìm kiếm sách.
- `BookRepository` làm việc với MySQL thông qua `PreparedStatement`.
- `DatabaseConnection` quản lý `Connection` theo mẫu Singleton.

## Kết luận
Bước này tạo nền tảng cho toàn bộ hệ thống. Sau khi xác nhận, chúng ta sẽ tiến hành Bước 2: thiết kế database và script SQL.
