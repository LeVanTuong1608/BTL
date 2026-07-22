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
