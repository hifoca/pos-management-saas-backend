# POS Management SaaS - Backend

REST API cho hệ thống quản lý bán hàng (POS) dạng SaaS nhiều cửa hàng. Mỗi cửa hàng (store) là một tenant, có chi nhánh, nhân viên, sản phẩm, tồn kho, khách hàng và đơn hàng riêng. Thanh toán đơn hàng và gói đăng ký qua cổng [SePay](https://sepay.vn) (VietQR).

Frontend: [pos-management-saas-frontend](https://github.com/hifoca/pos-management-saas-frontend)

## Công nghệ

| Thành phần      | Phiên bản / thư viện                                |
| ----------------- | ------------------------------------------------------- |
| Ngôn ngữ        | Java 21                                                 |
| Framework         | Spring Boot 4.0.6 (Web, Data JPA, Security, Validation) |
| Cơ sở dữ liệu | MySQL                                                   |
| Xác thực        | JWT (access token + refresh token) qua `jjwt`         |
| Tài liệu API    | springdoc-openapi (Swagger UI)                          |
| Cấu hình        | `dotenv-java` đọc file `.env`                     |
| Build             | Maven Wrapper (`mvnw`)                                |

## Chức năng

- Xác thực: đăng ký tenant, đăng nhập, refresh token, đăng xuất
- Phân quyền theo vai trò và permission (role, permission, user-role)
- Quản lý thông tin cửa hàng; mô hình dữ liệu có chi nhánh (branch)
- Gói đăng ký (subscription plan) và đăng ký gói cho cửa hàng
- Quản lý người dùng, danh sách thu ngân
- Danh mục, sản phẩm, tồn kho theo chi nhánh (giữ hàng, xác nhận, hoàn kho khi hủy đơn)
- Khách hàng và tích điểm
- Đơn hàng và thanh toán QR qua SePay (checkout + webhook)
- Cấu hình thanh toán của từng cửa hàng được mã hóa AES-256-GCM trước khi lưu

## Cấu trúc thư mục

```text
src/main/java/com/phamphu/saas/
├── configuration/   # Security, JWT filter, CORS, hằng số điểm thưởng
├── controller/      # REST controller, chia theo module
├── service/         # Nghiệp vụ (interface + impl)
├── repository/      # Spring Data JPA repository
├── modal/           # JPA entity
├── dto/             # Request / response DTO
├── mapper/          # Chuyển đổi entity <-> DTO
├── enums/           # Trạng thái đơn, thanh toán, gói đăng ký, ...
└── exception/       # Xử lý lỗi tập trung
```

## Yêu cầu

- JDK 21
- MySQL 8+ (mặc định `localhost:3306`, database `saas`)
- Không cần cài Maven, dùng `mvnw` đi kèm

## Chạy dự án

**1. Tạo database**

```sql
CREATE DATABASE saas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Bảng được Hibernate tự tạo khi chạy (`ddl-auto: update`).

**2. Cấu hình kết nối DB**

Mở `src/main/resources/application.yaml`, sửa `spring.datasource.username` và `spring.datasource.password` cho khớp MySQL trên máy bạn.

**3. Tạo file `.env`** ở thư mục gốc (file này đã nằm trong `.gitignore`, không được commit):

```env
JWT_ACCESS_SECRET=<chuỗi bí mật cho access token>
JWT_REFRESH_SECRET=<chuỗi bí mật cho refresh token>
JWT_ACCESS_EXPIRATION=<thời gian sống access token, mili giây>
JWT_REFRESH_EXPIRATION=<thời gian sống refresh token, mili giây>
APP_CRYPTO_KEY_BASE64=<khóa AES-256 (32 byte) mã hóa base64>
SEPAY_MERCHANT_ID=<merchant id SePay>
SEPAY_SECRET_KEY=<secret key SePay>
SEPAY_WEBHOOK_SECRET=<secret xác thực webhook SePay>
```

**4. Chạy**

```bash
# Linux / macOS / Git Bash
./mvnw spring-boot:run

# Windows PowerShell / cmd
.\mvnw.cmd spring-boot:run
```

API chạy tại `http://localhost:8080`.

## Tài liệu API

Sau khi chạy:

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api-docs

Các nhóm endpoint (prefix `/api/v1`):

| Prefix                                | Mô tả                                                             |
| ------------------------------------- | ------------------------------------------------------------------- |
| `/auth`                             | Đăng ký, đăng nhập, refresh, đăng xuất (không cần token) |
| `/users`                            | Thông tin người dùng, danh sách thu ngân                      |
| `/store`                            | Thông tin và cập nhật cửa hàng                                |
| `/subscriptions`, `/subscription` | Gói đăng ký và đăng ký gói                                 |
| `/category`                         | Danh mục                                                           |
| `/products`                         | Sản phẩm                                                          |
| `/customers`                        | Khách hàng                                                        |
| `/orders`                           | Đơn hàng                                                         |
| `/payment/webhooks`                 | Webhook từ SePay                                                   |

Mọi endpoint ngoài `/auth/**`, Swagger và `/error` đều yêu cầu đăng nhập. Sau khi gọi `/auth/login`, server trả access token và refresh token qua **cookie**; các request sau tự gửi cookie này (client cần bật `withCredentials`). Backend không đọc header `Authorization`.

CORS chỉ cho phép origin `http://localhost:5173` (Vite dev server), có bật credentials. Khi triển khai thật cần sửa trong `configuration/CorsConfig.java`.

## Build và test

```bash
./mvnw clean package     # build file jar trong target/
./mvnw test              # chạy test
```

## Lưu ý

- `ddl-auto: update` chỉ phù hợp khi phát triển. Production nên dùng công cụ migration (Flyway/Liquibase).
- Không commit `.env`. Không đưa secret JWT hoặc SePay vào `application.yaml`.
- Log `org.springframework.security` đang ở mức `TRACE`, nên hạ xuống khi triển khai thật.
