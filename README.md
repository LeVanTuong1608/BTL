# Hệ thống Quản lý Thư viện

## Mô tả
Dự án này xây dựng một ứng dụng Java Swing quản lý thư viện theo mô hình MVC, sử dụng JDBC và MySQL.

## Công nghệ sử dụng
- Java 17
- Java Swing
- JDBC
- MySQL
- Maven

## Cấu trúc chính
- `src/main/java/com/example/myapp/library/model`
- `src/main/java/com/example/myapp/library/view`
- `src/main/java/com/example/myapp/library/controller`
- `src/main/java/com/example/myapp/library/service`
- `src/main/java/com/example/myapp/library/repository`
- `src/main/java/com/example/myapp/library/database`

## Chạy ứng dụng
```bash
mvn -q -DskipTests compile
mvn -q -DskipTests exec:java -Dexec.mainClass=com.example.myapp.library.Main
```

## Cơ sở dữ liệu
- Tạo database `library_db`
- Chạy script SQL tại `docs/database/library_schema.sql`
