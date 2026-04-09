# BÀI 2 - THIẾT KẾ TRANG DANH SÁCH MÓN ĂN ĐỘNG

## 1. Cấu trúc đối tượng Dish

Dish gồm các thuộc tính:

- id: String → mã món ăn
- name: String → tên món
- price: double → giá tiền
- isAvailable: boolean → trạng thái (true: còn hàng, false: hết hàng)

---

## 2. Sơ đồ luồng Input → Output

[Client Request] -> GET /bai2/dishes -> Controller (DishController) - Service (DishService)
-> Trả về List<Dish> -> Model (addAttribute "dishes") ->View (dish-list.html - Thymeleaf)
-> Hiển thị danh sách món ăn15

---

## 3. Logic hiển thị

- Dùng th:each để lặp danh sách món ăn
- Nếu isAvailable = true → hiển thị "Còn hàng"
- Nếu isAvailable = false → hiển thị "Hết hàng" + chữ màu đỏ

---

## 4. Xử lý danh sách rỗng

Nếu:
- dishes == null
- hoặc dishes.isEmpty()

→ Hiển thị:

"Hiện tại nhà hàng đang cập nhật thực đơn, vui lòng quay lại sau"

---

## 5. Kết quả

- Hiển thị danh sách động từ Model
- Có xử lý điều kiện trạng thái
- Có xử lý dữ liệu rỗng