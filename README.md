# 🚗 EV Co-ownership System

Hệ thống quản lý đồng sở hữu & chia sẻ chi phí xe điện

---

## 📋 Yêu cầu hệ thống

- **Java**: JDK 17 trở lên
- **Maven**: 3.6+ 
- **Database**: SQL Server (hoặc có thể đổi sang MySQL/PostgreSQL)
- **IDE**: IntelliJ IDEA / Eclipse / VS Code

---

## 🚀 Cách chạy ứng dụng

### 1. Chuẩn bị Database

**SQL Server:**
- Tạo database: `ev_coownership`
- Hoặc để app tự tạo (nếu có quyền)

**Cấu hình database trong `application.properties`:**
```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=ev_coownership;...
spring.datasource.username=sa
spring.datasource.password=1234
```

### 2. Chạy ứng dụng

**Cách 1: Chạy từ IDE (IntelliJ/Eclipse)**
1. Mở project trong IDE
2. Tìm file `CoOwnerApplication.java`
3. Click chuột phải → `Run 'CoOwnerApplication'`

**Cách 2: Chạy bằng Maven**
```bash
# Compile và chạy
mvn spring-boot:run
```

**Cách 3: Build JAR và chạy**
```bash
# Build
mvn clean package

# Chạy JAR
java -jar target/ev-coownership-system-1.0.0.jar
```

### 3. Kiểm tra ứng dụng đã chạy

- Mở browser: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- API Docs: `http://localhost:8080/v3/api-docs`

---

## 🌐 Truy cập Web Interface

### Trang đăng nhập
- URL: `http://localhost:8080/html/login.html` hoặc `http://localhost:8080/` (tự động redirect)
- Email: `admin@example.com` / Password: `admin123` (Admin)
- Email: `demo@example.com` / Password: `123456` (User thường)

### Dashboard và các trang khác
- Dashboard: `http://localhost:8080/html/dashboard.html`
- Groups: `http://localhost:8080/html/groups.html`
- Vehicles: `http://localhost:8080/html/vehicles.html`
- Bookings: `http://localhost:8080/html/bookings.html`
- Expenses: `http://localhost:8080/html/expenses.html`
- Payments: `http://localhost:8080/html/payments.html`
- Votes: `http://localhost:8080/html/votes.html`
- Funds: `http://localhost:8080/html/funds.html`
- Reports: `http://localhost:8080/html/reports.html`

**Lưu ý:** Tất cả các trang sẽ tự động chuyển hướng về login nếu chưa đăng nhập.
- Admin → Admin Dashboard (tất cả dữ liệu)
- User → User Dashboard (dữ liệu của mình)

---

## 👤 Tài khoản mẫu (tự động tạo khi chạy app)

| Email | Password | Role | Mô tả |
|-------|----------|------|-------|
| `admin@example.com` | `admin123` | ADMIN, CO_OWNER | Admin user - xem tất cả dữ liệu |
| `demo@example.com` | `123456` | CO_OWNER | User thường - chỉ xem dữ liệu của mình |
| `batrungtin@gmail.com` | `123456789` | CO_OWNER | User thường |

---

## 🧪 Test API bằng Swagger

1. Mở: `http://localhost:8080/swagger-ui.html`
2. Click vào endpoint `/api/auth/login`
3. Click "Try it out"
4. Nhập:
   ```json
   {
     "email": "admin@example.com",
     "password": "admin123"
   }
   ```
5. Click "Execute"
6. Copy token từ response
7. Click nút "Authorize" ở trên cùng
8. Nhập: `Bearer <token vừa copy>`
9. Test các endpoint khác

---

## 🧪 Test API bằng cURL

### 1. Đăng nhập lấy token
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@example.com","password":"admin123"}'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### 2. Lấy thông tin user hiện tại
```bash
curl -X GET http://localhost:8080/api/auth/me \
  -H "Authorization: Bearer <token>"
```

### 3. Test Admin endpoints (cần token)
```bash
curl -X GET http://localhost:8080/api/admin/users \
  -H "Authorization: Bearer <token>"
```

---

## 🔍 Kiểm tra Database

Sau khi chạy app lần đầu, database sẽ tự động tạo các bảng:
- `users` - Người dùng
- `roles` - Vai trò (CO_OWNER, ADMIN)
- `user_roles` - Quan hệ user-role
- `groups` - Nhóm đồng sở hữu
- `ownership_shares` - Tỉ lệ sở hữu
- `vehicles` - Xe
- `bookings` - Đặt lịch
- ... và các bảng khác

**Kiểm tra trong SQL Server:**
```sql
-- Xem danh sách users
SELECT * FROM users;

-- Xem roles
SELECT * FROM roles;

-- Xem user roles
SELECT u.email, r.name as role_name 
FROM users u
JOIN user_roles ur ON u.id = ur.user_id
JOIN roles r ON ur.role_id = r.id;
```

---

## 🐛 Troubleshooting

**Lỗi kết nối database:**
- Kiểm tra SQL Server đang chạy
- Kiểm tra username/password trong `application.properties`
- Kiểm tra port (mặc định 1433)

**Lỗi port 8080 đã được sử dụng:**
- Đổi port trong `application.properties`: `server.port=8081`
- Hoặc tắt ứng dụng đang chạy trên port 8080

**Lỗi JWT token không hợp lệ:**
- Đăng nhập lại để lấy token mới
- Token có thời hạn 24 giờ (86400000 ms)

**Dashboard không hiển thị dữ liệu:**
- Kiểm tra console browser (F12) xem có lỗi API không
- Kiểm tra token có còn hợp lệ không
- Kiểm tra user có đúng role không (ADMIN vs CO_OWNER)

---

## 📝 API Endpoints chính

### Authentication
- `POST /api/auth/login` - Đăng nhập
- `GET /api/auth/me` - Lấy thông tin user hiện tại

### Admin (cần role ADMIN)
- `GET /api/admin/users` - Danh sách tất cả users
- `GET /api/admin/groups` - Danh sách tất cả groups
- `GET /api/admin/vehicles` - Danh sách tất cả vehicles
- `GET /api/admin/bookings` - Danh sách tất cả bookings
- `GET /api/admin/expenses` - Danh sách tất cả expenses

### User (cần authenticated)
- `GET /api/users` - Danh sách users (pagination)
- `POST /api/users/register` - Đăng ký user mới
- `GET /api/bookings` - Booking của user hiện tại
- `POST /api/bookings` - Tạo booking mới
- `GET /api/groups` - Danh sách groups
- `POST /api/groups` - Tạo group mới

Xem đầy đủ tại Swagger UI: `http://localhost:8080/swagger-ui.html`

---

## 🎯 Test Flow

1. **Chạy ứng dụng**: `mvn spring-boot:run`
2. **Mở browser**: `http://localhost:8080/html/login.html` hoặc `http://localhost:8080/`
3. **Đăng nhập với admin**: 
   - Email: `admin@example.com`
   - Password: `admin123`
4. **Kiểm tra Dashboard**: Xem admin dashboard với tất cả dữ liệu
5. **Đăng xuất và đăng nhập với user thường**:
   - Email: `demo@example.com`
   - Password: `123456`
6. **Kiểm tra Dashboard**: Xem user dashboard chỉ hiển thị dữ liệu của user đó

---

## 📚 Tech Stack

- **Backend**: Spring Boot 3.2.0, Spring Security, JWT
- **Database**: SQL Server (JPA/Hibernate)
- **API Docs**: Swagger/OpenAPI
- **Frontend**: HTML/CSS/JavaScript (vanilla)

---

## 👥 Team

- **Tín**: Auth & User module
- **Trinh**: Group & Ownership module
- **Lâm**: Vehicle & Exception Handler
- **Thắng**: Booking & Swagger
