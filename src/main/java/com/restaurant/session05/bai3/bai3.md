# BÀI 3 - MODULE CẬP NHẬT THÔNG TIN THỰC ĐƠN

## 1. Luồng dữ liệu (Data Flow)

### [View A - dish-list.html]
|

(Nhấn nút "Chỉnh sửa") ->
GET /bai3/edit/{id} -> Controller (AdminDishController) ->Nhận ID từ URL (@PathVariable) ->Service (AdminDishService)
-> Tìm Dish theo ID

IF tồn tại: -> addAttribute("dish", dish)
-> trả về edit-dish.html

IF không tồn tại:
-> addAttribute("error", "Không tìm thấy món ăn yêu cầu!")
-> redirect về /bai2/dishes

### [View B - edit-dish.html]
|
Hiển thị form + dữ liệu cũ
(th:object + th:field)