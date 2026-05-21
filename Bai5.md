Thiết kế luồng: Trình bày sơ đồ phân lớp xử lý. Tầng Controller làm gì? Tầng AOP làm gì? Tầng Service làm gì?.
Trả lời:

1. Tầng Controller: Nhận yêu cầu giao dịch giao dịch tài sản số từ phía client,
   chuyển thẳng tham số xuống tầng Service mà không cần check validation phức tạp tại đây
2. Tầng AOP (Aspect): Đóng vai trò là "Cỗ máy giám sát và Bộ lọc". Nằm chặn giữa Controller và Service. Nó tự động kiểm
   tra số tiền gửi <0 >, kiểm tra độ dài địa chỉ ví < 5 kí tự, và kiểm tra giao dịch lớn > 100000. Nếu vi
   phạm, nó chủ động ném lỗi để ngắt luồng ngay lập tức
3. Tầng Service: Nhiệm vụ là thực hiện đúng một việc: Cập nhật số dư/Ghi nhận giao dịch thành công
4. GlobalExceptionHandler: Gom tất cả các lỗi do AOP ném ra, đóng gói lại thành định
   dạng JSON chuẩn mã HTTP 400 (Bad Request) để gửi cho Client