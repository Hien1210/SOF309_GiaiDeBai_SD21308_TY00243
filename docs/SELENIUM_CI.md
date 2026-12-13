# Selenium CI

Workflow `.github/workflows/selenium.yml` khởi động Mini Shop trên Ubuntu 24.04, chờ trang `/login` sẵn sàng rồi chạy `mvn test -Pselenium` bằng Chrome qua Xvfb. Workflow chạy khi push, có pull request hoặc được kích hoạt thủ công.

Artifact `selenium-reports` chứa báo cáo Surefire, log máy chủ và ảnh chụp sau mỗi test trong `target/selenium-screenshots/`. Bước tải Artifact vẫn chạy khi test thất bại.

`TC_SE_06` hiện thất bại vì form trong `products.jsp` gửi `productId` còn `ProductServlet.doPost` đọc `id`. Giữ nguyên `src/main` theo quy định của đề mẫu; workflow cần phản ánh đúng thất bại này.
