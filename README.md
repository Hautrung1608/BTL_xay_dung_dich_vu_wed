# Bookstore REST API (Spring Boot + MySQL)

Ứng dụng Spring Boot cung cấp các RESTful API CRUD cho 4 bảng:

| Bảng        | Cột                                                     |
|-------------|---------------------------------------------------------|
| `category`  | id, name, description                                   |
| `publisher` | id, name, email                                         |
| `author`    | id, name, email                                         |
| `book`      | id, title, author_id (FK → author.id), category_id (FK → category.id), quantity |

## Yêu cầu
- JDK 25+
- Maven 3.9+ (hoặc chạy bằng IntelliJ / Eclipse / VS Code)
- MySQL 8

## Cách chạy
1. Sửa `username` / `password` MySQL trong `src/main/resources/application.properties`.
2. (Tuỳ chọn) Chạy `database.sql` để tạo CSDL `bookstore_db` và dữ liệu mẫu.
   Nếu không chạy, Hibernate (`ddl-auto=update`) sẽ tự tạo database và bảng.
3. Chạy ứng dụng:
   ```
   mvn spring-boot:run
   ```
   Server chạy tại `http://localhost:8080`.

### Chạy trên máy hiện tại (XAMPP + JDK của VS Code)
- Database: MariaDB của XAMPP, cổng **3308**, user `root`, không mật khẩu (đã cấu hình sẵn).
- Bật MySQL trong XAMPP Control Panel, rồi mở PowerShell tại thư mục project:
  ```powershell
  $env:JAVA_HOME="$env:USERPROFILE\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64"
  & "$env:USERPROFILE\tools\apache-maven-3.9.9\bin\mvn.cmd" spring-boot:run
  ```

## Cấu trúc
```
src/main/java/com/example/bookstore
├── BookstoreApplication.java
├── entity/       Category, Publisher, Author, Book
├── repository/   JpaRepository cho từng bảng
├── dto/          BookRequest (dữ liệu vào khi thêm/sửa sách)
├── service/      Xử lý nghiệp vụ
├── controller/   REST controllers
└── exception/    Xử lý lỗi chung (404, 400, 409)
```

## Danh sách API

### Category – `/api/categories`
| Method | URL                         | Mô tả                         |
|--------|-----------------------------|-------------------------------|
| GET    | /api/categories             | Lấy tất cả (lọc `?name=`)     |
| GET    | /api/categories/{id}        | Lấy theo id                   |
| POST   | /api/categories             | Thêm mới                      |
| PUT    | /api/categories/{id}        | Cập nhật                      |
| DELETE | /api/categories/{id}        | Xoá (409 nếu còn sách)        |

### Publisher – `/api/publishers`
| Method | URL                         | Mô tả                         |
|--------|-----------------------------|-------------------------------|
| GET    | /api/publishers             | Lấy tất cả (lọc `?name=`)     |
| GET    | /api/publishers/{id}        | Lấy theo id                   |
| POST   | /api/publishers             | Thêm mới                      |
| PUT    | /api/publishers/{id}        | Cập nhật                      |
| DELETE | /api/publishers/{id}        | Xoá                           |

### Author – `/api/authors`
| Method | URL                         | Mô tả                         |
|--------|-----------------------------|-------------------------------|
| GET    | /api/authors                | Lấy tất cả (lọc `?name=`)     |
| GET    | /api/authors/{id}           | Lấy theo id                   |
| POST   | /api/authors                | Thêm mới                      |
| PUT    | /api/authors/{id}           | Cập nhật                      |
| DELETE | /api/authors/{id}           | Xoá (409 nếu còn sách)        |

### Book – `/api/books`
| Method | URL                         | Mô tả                                              |
|--------|-----------------------------|----------------------------------------------------|
| GET    | /api/books                  | Lấy tất cả (lọc `?title=`, `?categoryId=`, `?authorId=`) |
| GET    | /api/books/{id}             | Lấy theo id                                        |
| POST   | /api/books                  | Thêm mới                                           |
| PUT    | /api/books/{id}             | Cập nhật                                           |
| DELETE | /api/books/{id}             | Xoá                                                |

## Ví dụ body JSON

**POST /api/categories**
```json
{ "name": "Khoa học", "description": "Sách khoa học phổ thông" }
```

**POST /api/publishers**
```json
{ "name": "NXB Trẻ", "email": "nxbtre@gmail.com" }
```

**POST /api/authors**
```json
{ "name": "Nguyễn Nhật Ánh", "email": "nguyennhatanh@gmail.com" }
```

**POST /api/books**
```json
{ "title": "Lập trình Spring Boot", "authorId": 1, "categoryId": 1, "quantity": 10 }
```

Kết quả trả về của sách:
```json
{
  "id": 5,
  "title": "Lập trình Spring Boot",
  "author":   { "id": 1, "name": "Nguyen Van A", "email": "nguyenvana@gmail.com" },
  "category": { "id": 1, "name": "Lap trinh", "description": "..." },
  "quantity": 10
}
```

## Mã trạng thái HTTP
- `200 OK` – lấy / cập nhật thành công
- `201 Created` – thêm mới thành công
- `204 No Content` – xoá thành công
- `400 Bad Request` – dữ liệu không hợp lệ
- `404 Not Found` – không tìm thấy bản ghi
- `409 Conflict` – vi phạm ràng buộc (trùng email, còn sách tham chiếu…)

## Test nhanh bằng curl
```bash
curl http://localhost:8080/api/books
curl -X POST http://localhost:8080/api/categories -H "Content-Type: application/json" -d "{\"name\":\"Khoa hoc\",\"description\":\"Sach khoa hoc\"}"
curl -X PUT  http://localhost:8080/api/books/1 -H "Content-Type: application/json" -d "{\"title\":\"Java nang cao\",\"authorId\":1,\"categoryId\":1,\"quantity\":5}"
curl -X DELETE http://localhost:8080/api/books/1
```
