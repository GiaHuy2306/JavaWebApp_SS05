# BÀI 4 - TỐI ƯU HÓA CẤU TRÚC GIAO DIỆN (DRY)

## 1. So sánh 2 cách tiếp cận

| Tiêu chí | (A) Copy-Paste Header/Footer | (B) Layout Dialect (layout:decorate) |
|----------|---------------|--------------------------------------|
| Tính DRY | Vi phạm (lặp code) | Tuân thủ DRY                         |
| Bảo trì | Khó (sửa nhiều file) | Dễ (sửa 1 nơi)                       |
| Tái sử dụng | Kém | Cao                                  |
| Mở rộng | Khó thêm layout mới | Dễ mở rộng                           |
| Độ phức tạp | Đơn giản ban đầu | Phức tạp hơn lúc setup               |
| Tính chuyên nghiệp | Thấp | Cao                                  |
| Quy mô nhỏ | Có thể chấp nhận | Hơi dư thừa                          |
| Quy mô lớn | Không phù hợp | Rất phù hợp                          |

---

## 2. Kết luận

- Copy-paste phù hợp với project nhỏ, demo nhanh
- Layout Dialect phù hợp với hệ thống thực tế, cần bảo trì lâu dài

=> Layout Dialect giúp giảm trùng lặp, tăng khả năng quản lý và mở rộng

## 3. Vì sao phải đăng ký LayoutDialect?

Thymeleaf mặc định chỉ hỗ trợ Standard Dialect.

Các thuộc tính như:
- layout:decorate
- layout:fragment

KHÔNG thuộc Standard Dialect

Chúng thuộc về Layout Dialect (thư viện mở rộng)

Nếu không đăng ký:
- Thymeleaf sẽ không hiểu các thuộc tính layout:*
- Gây lỗi hoặc bỏ qua layout

## Kết luận

Việc đăng ký LayoutDialect giúp:
- Kích hoạt cơ chế layout template
- Cho phép tái sử dụng giao diện
- Hỗ trợ kiến trúc DRY