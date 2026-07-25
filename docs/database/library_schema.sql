CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS roles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20),
    role_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_users_role (role_id),
    CONSTRAINT fk_users_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS authors (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    nationality VARCHAR(100),
    biography TEXT,
    INDEX idx_authors_name (name)
);

CREATE TABLE IF NOT EXISTS publishers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    phone VARCHAR(20),
    INDEX idx_publishers_name (name)
);

CREATE TABLE IF NOT EXISTS book_categories (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

CREATE TABLE IF NOT EXISTS books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(50) NOT NULL UNIQUE,
    title VARCHAR(255) NOT NULL,
    author_id INT,
    category_id INT,
    publisher_id INT,
    publish_year INT,
    isbn VARCHAR(20),
    quantity INT NOT NULL DEFAULT 0,
    price DOUBLE DEFAULT 0,
    status VARCHAR(20) DEFAULT 'AVAILABLE',
    INDEX idx_books_title (title),
    INDEX idx_books_code (code),
    INDEX idx_books_author (author_id),
    INDEX idx_books_category (category_id),
    INDEX idx_books_publisher (publisher_id),
    CONSTRAINT fk_books_author FOREIGN KEY (author_id) REFERENCES authors(id),
    CONSTRAINT fk_books_category FOREIGN KEY (category_id) REFERENCES book_categories(id),
    CONSTRAINT fk_books_publisher FOREIGN KEY (publisher_id) REFERENCES publishers(id)
);

CREATE TABLE IF NOT EXISTS readers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(50) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    address VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_readers_name (full_name)
);

CREATE TABLE IF NOT EXISTS employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(50) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    position VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_employees_name (full_name)
);

CREATE TABLE IF NOT EXISTS borrow_tickets (
    id INT PRIMARY KEY AUTO_INCREMENT,
    ticket_code VARCHAR(50) NOT NULL UNIQUE,
    reader_id INT NOT NULL,
    employee_id INT NOT NULL,
    borrow_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'BORROWING',
    fine_amount DOUBLE DEFAULT 0,
    INDEX idx_borrow_reader (reader_id),
    INDEX idx_borrow_employee (employee_id),
    INDEX idx_borrow_status (status),
    CONSTRAINT fk_borrow_reader FOREIGN KEY (reader_id) REFERENCES readers(id),
    CONSTRAINT fk_borrow_employee FOREIGN KEY (employee_id) REFERENCES employees(id)
);

CREATE TABLE IF NOT EXISTS borrow_details (
    id INT PRIMARY KEY AUTO_INCREMENT,
    ticket_id INT NOT NULL,
    book_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    returned_quantity INT NOT NULL DEFAULT 0,
    INDEX idx_detail_ticket (ticket_id),
    INDEX idx_detail_book (book_id),
    CONSTRAINT fk_detail_ticket FOREIGN KEY (ticket_id) REFERENCES borrow_tickets(id),
    CONSTRAINT fk_detail_book FOREIGN KEY (book_id) REFERENCES books(id)
);

INSERT INTO roles (name, description) VALUES
('ADMIN', 'Quản trị hệ thống'),
('LIBRARIAN', 'Thủ thư'),
('READER', 'Độc giả');
-- =========================
-- USERS
-- =========================
INSERT INTO users(username, password, full_name, email, phone, role_id) VALUES
('admin', '123456', 'Nguyễn Văn Admin', 'admin@library.com', '0901000001', 1),
('librarian1', '123456', 'Trần Thị Lan', 'lan@library.com', '0901000002', 2),
('librarian2', '123456', 'Phạm Minh Đức', 'duc@library.com', '0901000003', 2),
('readeruser', '123456', 'Lê Văn An', 'an@library.com', '0901000004', 3);

-- =========================
-- AUTHORS
-- =========================
INSERT INTO authors(name, nationality, biography) VALUES
('Nam Cao', 'Việt Nam', 'Nhà văn hiện thực'),
('Nguyễn Nhật Ánh', 'Việt Nam', 'Tác giả văn học thiếu nhi'),
('Tô Hoài', 'Việt Nam', 'Tác giả Dế Mèn Phiêu Lưu Ký'),
('J. K. Rowling', 'Anh', 'Tác giả Harry Potter'),
('George Orwell', 'Anh', 'Tác giả 1984');

-- =========================
-- PUBLISHERS
-- =========================
INSERT INTO publishers(name, address, phone) VALUES
('NXB Trẻ', 'TP Hồ Chí Minh', '028111111'),
('NXB Kim Đồng', 'Hà Nội', '024222222'),
('NXB Giáo Dục', 'Hà Nội', '024333333');

-- =========================
-- BOOK CATEGORIES
-- =========================
INSERT INTO book_categories(name, description) VALUES
('Tiểu thuyết', 'Sách tiểu thuyết'),
('Thiếu nhi', 'Sách dành cho thiếu nhi'),
('Khoa học', 'Sách khoa học'),
('Lập trình', 'Sách CNTT');

-- =========================
-- BOOKS
-- =========================
INSERT INTO books
(code, title, author_id, category_id, publisher_id, publish_year, isbn, quantity, price, status)
VALUES
('B001', 'Lão Hạc', 1, 1, 1, 2018, '978000000001', 10, 55000, 'AVAILABLE'),
('B002', 'Chí Phèo', 1, 1, 1, 2019, '978000000002', 8, 60000, 'AVAILABLE'),
('B003', 'Mắt Biếc', 2, 1, 1, 2020, '978000000003', 15, 85000, 'AVAILABLE'),
('B004', 'Cho Tôi Xin Một Vé Đi Tuổi Thơ', 2, 2, 2, 2017, '978000000004', 12, 78000, 'AVAILABLE'),
('B005', 'Dế Mèn Phiêu Lưu Ký', 3, 2, 2, 2016, '978000000005', 20, 65000, 'AVAILABLE'),
('B006', 'Harry Potter 1', 4, 1, 1, 2015, '978000000006', 7, 120000, 'AVAILABLE'),
('B007', '1984', 5, 1, 3, 2018, '978000000007', 6, 110000, 'AVAILABLE'),
('B008', 'Java Cơ Bản', 3, 4, 3, 2023, '978000000008', 18, 95000, 'AVAILABLE');

-- =========================
-- READERS
-- =========================
INSERT INTO readers(code, full_name, email, phone, address) VALUES
('DG001', 'Lê Văn An', 'an@gmail.com', '0911111111', 'Hà Nội'),
('DG002', 'Nguyễn Thị Bình', 'binh@gmail.com', '0911111112', 'Đà Nẵng'),
('DG003', 'Trần Quốc Cường', 'cuong@gmail.com', '0911111113', 'Hải Phòng'),
('DG004', 'Phạm Thu Hà', 'ha@gmail.com', '0911111114', 'TP Hồ Chí Minh'),
('DG005', 'Đỗ Minh Khang', 'khang@gmail.com', '0911111115', 'Nam Định');

-- =========================
-- EMPLOYEES
-- =========================
INSERT INTO employees(code, full_name, email, phone, position) VALUES
('NV001', 'Nguyễn Văn Hùng', 'hung@library.com', '0988111111', 'Thủ thư'),
('NV002', 'Trần Thị Mai', 'mai@library.com', '0988222222', 'Quản lý');

-- =========================
-- BORROW TICKETS
-- =========================
INSERT INTO borrow_tickets
(ticket_code, reader_id, employee_id, borrow_date, due_date, return_date, status, fine_amount)
VALUES
('PM001', 1, 1, '2026-07-01', '2026-07-10', NULL, 'BORROWING', 0),
('PM002', 2, 1, '2026-07-02', '2026-07-12', '2026-07-11', 'RETURNED', 0),
('PM003', 3, 2, '2026-07-05', '2026-07-15', NULL, 'BORROWING', 0),
('PM004', 4, 2, '2026-06-20', '2026-06-30', '2026-07-05', 'LATE', 50000);

-- =========================
-- BORROW DETAILS
-- =========================
INSERT INTO borrow_details(ticket_id, book_id, quantity, returned_quantity) VALUES
(1, 1, 1, 0),
(1, 3, 1, 0),
(2, 5, 1, 1),
(2, 8, 1, 1),
(3, 6, 1, 0),
(3, 7, 1, 0),
(4, 2, 1, 1),
(4, 4, 2, 2);