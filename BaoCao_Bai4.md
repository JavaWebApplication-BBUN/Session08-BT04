# Báo Cáo Bài 4: Nỗi đau "Mật khẩu không khớp"

**Học viên:** [Điền tên của bạn]

## Phần 1 - Phân tích & Đề xuất đa giải pháp

### 1. Xác định Input/Output
*   **Input:** Đối tượng dữ liệu (DTO) được hứng từ màn hình form Đăng ký, bao gồm 3 trường: `username`, `password`, và `confirmPassword`.
*   **Output:** 
    *   **Thành công:** Thông báo "Đăng ký thành công" và hiển thị form rỗng.
    *   **Thất bại:** Trả lại form đăng ký kèm theo các thông báo lỗi (ví dụ: lỗi trống dữ liệu, lỗi hai mật khẩu không giống nhau).

### 2. Đề xuất 2 giải pháp kỹ thuật
*   **Giải pháp 1:** Xử lý thủ công bên trong Controller hoặc Service (sử dụng các câu lệnh `if-else` để so sánh).
*   **Giải pháp 2:** Viết một **Custom Validation** áp dụng ở cấp độ Class (Class-Level Annotation) và gắn trực tiếp lên trên đầu class DTO.

---

## Phần 2 - So sánh & Lựa chọn

### 1. Bảng so sánh 2 giải pháp

| Tiêu chí | Giải pháp 1: Xử lý thủ công (if-else) | Giải pháp 2: Custom Validation (Class-Level) |
| :--- | :--- | :--- |
| **Số lượng Boilerplate code** | Nhiều. Code bị rườm rà do phải viết lặp đi lặp lại các đoạn if-else check null và equals ở nhiều chỗ. | Rất ít. Code ngắn gọn, gọn gàng, chỉ việc gắn Annotation lên đầu Class. |
| **Khả năng tái sử dụng** | Rất thấp. Nếu có form "Đổi mật khẩu" hay "Cập nhật tài khoản", lại phải viết lại đoạn logic if-else y hệt. | Rất cao. Viết 1 annotation `@FieldMatch` linh hoạt, có thể dùng đi dùng lại cho mọi Form có tính chất so sánh 2 trường bất kỳ. |
| **Separation of Concerns (Phân tách trách nhiệm)** | Kém. Controller hoặc Service phải tự mình gánh thêm logic kiểm tra dữ liệu đầu vào. | Cực tốt. Logic xác thực được tách riêng biệt hoàn toàn sang tầng Validation. Controller giữ được sự "trong sáng", chỉ làm đúng nhiệm vụ điều hướng. |

### 2. Chốt giải pháp
*   **Lựa chọn:** Giải pháp 2 (Viết Custom Validation ở cấp độ Class).
*   **Lý do:** Đây là giải pháp tiêu chuẩn khi làm việc với Spring MVC (Best Practice). Nó đảm bảo code dễ bảo trì, tính tái sử dụng cực kỳ cao, phòng tránh tốt các bẫy NullPointerException nhờ vào logic tập trung tại lớp Validator, và Controller tuân thủ triệt để nguyên tắc Separation of Concerns.
