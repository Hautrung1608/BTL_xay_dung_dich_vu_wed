-- Script tao CSDL va du lieu mau (chay trong MySQL Workbench / mysql CLI)
CREATE DATABASE IF NOT EXISTS bookstore_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bookstore_db;

DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS author;
DROP TABLE IF EXISTS category;
DROP TABLE IF EXISTS publisher;

CREATE TABLE category (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE publisher (
    id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE
);

CREATE TABLE author (
    id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE
);

CREATE TABLE book (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(200) NOT NULL,
    author_id   BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    quantity    INT NOT NULL DEFAULT 0,
    CONSTRAINT fk_book_author   FOREIGN KEY (author_id)   REFERENCES author(id),
    CONSTRAINT fk_book_category FOREIGN KEY (category_id) REFERENCES category(id)
);

INSERT INTO category (name, description) VALUES
('Lap trinh', 'Sach ve lap trinh va cong nghe phan mem'),
('Van hoc',   'Tieu thuyet, truyen ngan'),
('Kinh te',   'Sach kinh doanh, tai chinh');

INSERT INTO publisher (name, email) VALUES
('NXB Tre',      'nxbtre@gmail.com'),
('NXB Kim Dong', 'nxbkimdong@gmail.com'),
('NXB Giao duc', 'nxbgiaoduc@gmail.com');

INSERT INTO author (name, email) VALUES
('Nguyen Van A',     'nguyenvana@gmail.com'),
('To Hoai',          'tohoai@gmail.com'),
('Robert Kiyosaki',  'robertkiyosaki@gmail.com');

INSERT INTO book (title, author_id, category_id, quantity) VALUES
('Lap trinh Java co ban',  1, 1, 20),
('Spring Boot thuc chien', 1, 1, 15),
('De men phieu luu ky',    2, 2, 30),
('Cha giau cha ngheo',     3, 3, 12);
