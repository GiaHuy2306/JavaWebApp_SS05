# BÀI 5 - SMART ORDER

## 1. Kiến trúc 3 tầng

Client (View - Thymeleaf) → OrderController → OrderService → OrderRepository (in-memory)

---

## 2. Data Flow

GET /bai5/order -> OrderController -> OrderService (tính tổng tiền)
-> OrderRepository (lấy dữ liệu) -> Model (order, totalPrice)
->View (order.html)

---

## 3. Nguyên tắc "Dumb View"

- View KHÔNG tính toán
- Tổng tiền = Service xử lý
- HTML chỉ hiển thị

---

## 4. Natural Templating

- HTML chứa sẵn dữ liệu mẫu (mock)
- Khi chạy server -> Thymeleaf override bằng th:text

---

## 5. Bảo mật /WEB-INF

- Thư mục /WEB-INF không truy cập trực tiếp từ trình duyệt
- Chỉ có Controller + ViewResolver mới render được
- Ngăn người dùng truy cập trái phép file .html
