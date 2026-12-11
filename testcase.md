# TÀI LIỆU TEST CASE (`testcase.md`)

> **Hướng dẫn cho sinh viên:** Điền đầy đủ các test case đã thiết kế (từ Y2) và cập nhật kết quả sau khi chạy code test ở Y3, Y4. Ghi rõ từng test case thuộc phần nào (**JUnit**, **TestNG**, hoặc **Selenium**).

---

## 1. Phần JUnit 5 — Unit Test (Tầng `Service`)
*Phạm vi: `AuthService`, `ProductService`, `DiscountService`.*

| Mã TC | Tên Test Case | Class / Method đích | Input | Expected Result | Trạng thái (Pass/Fail) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC_JU_01 | Login hợp lệ | `AuthService.login` | `username="admin", password="Admin@123"` | Trả về `User` có `username="admin"` | Pass |
| TC_JU_02 | Login username rỗng | `AuthService.login` | `username="", password="Admin@123"` | Throw `IllegalArgumentException` | Pass |
| TC_JU_03 | Login tài khoản bị khóa | `AuthService.login` | `username="lockeduser", password="Lock@123"` | Throw `IllegalStateException` ("Tai khoan da bi khoa") | Pass |
| TC_JU_04 | Password đúng biên dưới (6 ký tự, có hoa+số) | `AuthService.isValidPassword` | `"Abc123"` | Trả về `true` | Pass |
| TC_JU_05 | Biên dưới không giảm (qty=4) | `DiscountService.calculateFinalPrice` | `unitPrice=100000, qty=4, coupon=""` | `400000` | Pass |
| TC_JU_06 | Biên dưới giảm 5% (qty=5) | `DiscountService.calculateFinalPrice` | `unitPrice=100000, qty=5, coupon=""` | `475000` | Pass |
| TC_JU_07 | Coupon SALE10 đạt mức tối đa 100.000 | `DiscountService.calculateFinalPrice` | `unitPrice=200000, qty=10, coupon="SALE10"` | `1700000` (giảm thêm bị chặn trần đúng 100.000) | Pass |
| TC_JU_08 | Coupon không hợp lệ | `DiscountService.calculateFinalPrice` | `unitPrice=100000, qty=5, coupon="ABC"` | Throw `IllegalArgumentException` | Pass |
| TC_JU_09 | Tạo sản phẩm hợp lệ, code tự viết hoa | `ProductService.create` | `code="sp005", name="Ban phim", price=150000, quantity=10, category="PC"` | Trả `Product` có `code="SP005"` | Pass |
| TC_JU_10 | Tên sản phẩm dưới biên (2 ký tự) | `ProductService.create` | `name="AB"` (các field khác hợp lệ) | Throw `IllegalArgumentException` | Pass |
| TC_JU_11 | Giá đúng biên trên (1 tỷ) | `ProductService.create` | `price=1000000000` (các field khác hợp lệ) | Tạo thành công, không throw | Pass |
| TC_JU_12 | Tìm kiếm keyword rỗng | `ProductService.search` | `keyword=""` | Trả về toàn bộ danh sách sản phẩm (bằng `findAll()`) | Pass |

---

## 2. Phần TestNG — Servlet / Integration & Group Test (Tầng `Servlet`)
*Phạm vi: `LoginServlet`, `RegisterServlet`, `ProductServlet` (có gắn `groups = {"smoke", ...}`).*

| Mã TC | Tên Test Case | Class / Method đích | Group | Input | Expected Result | Trạng thái (Pass/Fail) |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| TC_TN_01 | Login thành công | `LoginServlet.doPost` | `smoke` | `username="admin", password="Admin@123"` | `session.setAttribute("currentUser", ...)`; `sendRedirect("/products")` | Pass |
| TC_TN_02 | Login sai mật khẩu | `LoginServlet.doPost` | `regression` | `username="admin", password="SaiRoi"` | `req.setAttribute("error", ...)`; forward `login.jsp` | Pass |
| TC_TN_03 | Login tài khoản bị khóa | `LoginServlet.doPost` | `regression` | `username="lockeduser", password="Lock@123"` | `req.setAttribute("error", "Tai khoan da bi khoa")`; forward `login.jsp` | Pass |
| TC_TN_04 | Đăng ký thành công | `RegisterServlet.doPost` | `smoke` | `username="newuser1", email="new1@mail.com", password="Abc123", confirmPassword="Abc123"` | `sendRedirect("/login?registered=true")` | Pass |
| TC_TN_05 | Đăng ký trùng username | `RegisterServlet.doPost` | `regression` | `username="admin"` (đã tồn tại, field khác hợp lệ) | `req.setAttribute("error", ...)`; forward `register.jsp` | Pass |
| TC_TN_06 | Xem danh sách sản phẩm khi đã đăng nhập | `ProductServlet.doGet` | `smoke` | Session có `currentUser`; `keyword=null` | `req.setAttribute("products", list)`; forward `products.jsp` | Pass |
| TC_TN_07 | Truy cập sản phẩm khi chưa đăng nhập | `ProductServlet.doGet` | `regression` | `req.getSession(false)` trả `null` | `sendRedirect("/login")` | Pass |
| TC_TN_08 | Thêm sản phẩm với giá không phải số | `ProductServlet.doPost` | `regression` | `price="abc"` (field khác hợp lệ) | `req.setAttribute("error", "Gia hoac so luong phai la so hop le")`; forward `products.jsp` | Pass |

---

## 3. Phần Selenium — E2E UI Automation Test (Các trang `JSP`)
*Phạm vi: Đăng ký (`/register`), Đăng nhập (`/login`), CRUD Sản phẩm (`/products`).*

| Mã TC | Tên Test Case | Trang / Page Object | Các bước thực hiện | Expected Result | Trạng thái (Pass/Fail) |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC_SE_01 | Đăng ký thành công | `RegisterPage` | Mở `/register`, nhập username/email/password/confirmPassword hợp lệ, bấm `#btn-register` | Chuyển sang `/login?registered=true` | Pass |
| TC_SE_02 | Đăng ký username đã tồn tại | `RegisterPage` | Mở `/register`, nhập `username="admin"` (đã tồn tại), bấm `#btn-register` | Vẫn ở `register.jsp`, hiện `#error-msg` | Pass |
| TC_SE_03 | Đăng nhập thành công | `LoginPage` | Nhập `admin`, `Admin@123`, bấm `#btn-login` | Chuyển sang `/products` | Pass |
| TC_SE_04 | Đăng nhập sai mật khẩu | `LoginPage` | Nhập `admin`, `SaiRoi`, bấm `#btn-login` | Vẫn ở `login.jsp`, hiện `#error-msg` | Pass |
| TC_SE_05 | Thêm sản phẩm mới (Create) | `ProductPage` | Đăng nhập trước, nhập mã/tên/giá/số lượng/danh mục hợp lệ, bấm `#btn-save` | Hiện `#success-msg` = "Them san pham thanh cong!"; sản phẩm mới xuất hiện trong `#product-table` | Pass |
| TC_SE_06 | Sửa sản phẩm, giữ nguyên mã (Update) | `ProductPage` | Bấm `#btn-edit-{id}` của `SP001`, đổi giá, bấm `#btn-save` | Hiện `#success-msg` = "Cap nhat san pham thanh cong!" | **Fail** — Server trả lỗi `"Ma san pham da ton tai: SP001"`. Nguyên nhân: `products.jsp` gửi ID sản phẩm qua field tên `productId`, nhưng `ProductServlet.doPost` lại đọc `req.getParameter("id")` (sai tên tham số) → `idParam` luôn `null` → servlet luôn gọi `create(...)` thay vì `update(...)` → trùng mã khi giữ nguyên code. Đây là lỗi tích hợp JSP–Servlet thật trong `src/main`, không sửa theo quy định đề bài. |
| TC_SE_07 | Xóa sản phẩm (Delete) | `ProductPage` | Thêm 1 sản phẩm mới rồi bấm `#btn-delete-{id}` của sản phẩm đó | Hiện `#success-msg` = "Xoa san pham thanh cong!"; sản phẩm không còn trong `#product-table` | Pass |
| TC_SE_08 | Tìm kiếm sản phẩm theo mã | `ProductPage` | Nhập `SP001` vào `#search-input`, bấm `#btn-search` | `#product-table` vẫn còn dòng `SP001` | Pass |
