# Sửa lỗi cấu hình Thymeleaf trong Spring MVC

## 1. Các lỗi phát hiện

### Lỗi 1: Sai định dạng file
- Cấu hình sử dụng `.jsp`
- Thymeleaf chỉ hỗ trợ `.html`

### Lỗi 2: Sai thư mục chứa view
- Đang dùng `/WEB-INF/views`
- Đúng phải là `/WEB-INF/templates/`

### Lỗi 3: Thiếu cấu hình quan trọng
- Chưa cấu hình `SpringTemplateEngine`
- Chưa cấu hình `ThymeleafViewResolver`

---

## 2. Cách khắc phục

- Đổi suffix từ `.jsp` → `.html`
- Đổi prefix sang `/WEB-INF/templates/`
- Bổ sung đầy đủ 3 Bean:
    - TemplateResolver
    - TemplateEngine
    - ViewResolver

---

## 3. Kết quả

- Hệ thống render đúng file `.html`
- Không còn lỗi HTTP 500
- Giao diện hiển thị đúng với Thymeleaf