# Order Management System

## 1. Yêu cầu về nghiệp vụ:

- Mỗi đơn hàng (`Order`) bao gồm: id (String), customerName (String), totalAmount (double), và status (PENDING, COMPLETED, CANCELED).

- Hệ thống cần lọc ra các đơn hàng có giá trị lớn hơn 500$ và chuyển trạng thái của chúng sang COMPLETED.

- Tính tổng doanh thu từ tất cả các đơn hàng đã hoàn thành.

## 2. Yêu cầu về kỹ thuật (Áp dụng kiến thức đã học)

- Java OOP: Tạo class `Order` với đầy đủ các thuộc tính.

- Dependency Injection: \* Tạo một Interface `OrderRepository` để lấy dữ liệu đơn hàng.

- Tạo một Class `OrderService` và "tiêm" (Inject) `OrderRepository` vào thông qua Constructor Injection.

- Stream API: Sử dụng Stream để lọc, biến đổi và tính toán dữ liệu trong `OrderService`.

- Bean Lifecycle: Trong class `OrderService`, hãy sử dụng `@PostConstruct` để in ra dòng chữ: "Dữ liệu đơn hàng đã được tải thành công!" ngay khi ứng dụng khởi động.
