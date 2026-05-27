TỔNG HỢP PHẦN 1: PHÂN TÍCH LOGIC & LÝ THUYẾT
1. Lỗi hiển thị "Movie@3a1b2c3d..."
   Nguyên nhân: Phương thức toString() mặc định của Java trả về định dạng ClassName@HashCode. Khi bạn trả về String, Spring Boot hiểu đó là nội dung văn bản thuần túy (text/plain) và gửi thẳng cho trình duyệt.

Cách giải quyết: Trả về đối tượng List<Movie> hoặc Movie. Spring Boot sẽ kích hoạt Jackson Library để tự động chuyển đổi đối tượng sang định dạng JSON ([{"movieId":"M001", "title":"Inception"...}, ...]) và tự động set header Content-Type: application/json cho bạn.

2. POST hay PUT cho đơn hàng?
   POST: Dùng để tạo mới tài nguyên. Server sẽ tự sinh ra ID (định danh). Không có tính Idempotent (gửi lại yêu cầu nhiều lần sẽ tạo nhiều đơn hàng).

PUT: Dùng để cập nhật toàn bộ tài nguyên đã biết trước ID. Có tính Idempotent (gửi lại yêu cầu nhiều lần thì kết quả cuối cùng vẫn là cập nhật giá trị đó).

Kết luận: Đồng nghiệp B đúng. Đặt hàng là hành động tạo mới tài nguyên, nên dùng POST.

3. @PathVariable vs @RequestParam
   @PathVariable: Dùng cho dữ liệu là một phần của URL (định danh tài nguyên). Ví dụ: GET /movies/M001 (xác định chính xác bộ phim nào).

@RequestParam: Dùng cho các tham số lọc, tìm kiếm, sắp xếp. Ví dụ: GET /movies?genre=Sci-Fi (xác định bộ lọc trên tập hợp tài nguyên).

Tại sao không hoán đổi: URL chuẩn RESTful phải nhất quán. Nếu để /movies/Sci-Fi thì server không biết "Sci-Fi" là ID phim hay là thể loại. Sử dụng RequestParam giúp đường dẫn rõ ràng và linh hoạt hơn cho các bộ lọc phức tạp.

4. Lỗi khai báo của Junior Dev
   Lỗi 1 (Sai Method): Dùng @PostMapping cho logic cập nhật. Theo REST, hành động cập nhật phải dùng @PutMapping hoặc @PatchMapping.

Lỗi 2 (Sai thiết kế URL): Đường dẫn có chứa ID nên là /products/{productId} nhưng không được phép đặt trùng method với operation khác. Ngoài ra, việc trả về trực tiếp đối tượng mà không xử lý các mã trạng thái (ResponseEntity) khiến client không biết được kết quả thực sự (Thành công hay ID không tồn tại).

5. Thiết kế API Hệ thống đặt vé
   Triết lý thiết kế:

GET /trips: Sử dụng GET vì là hành động đọc dữ liệu (an toàn).

POST /tickets: Dùng POST vì đặt vé là tạo mới một đơn hàng (tài nguyên).

PUT /tickets/{id}: Dùng PUT vì là cập nhật thông tin trên vé đã có ID.

Versioning (/api/v1): Đây là thực hành bắt buộc trong các dự án chuyên nghiệp, cho phép bạn nâng cấp API trong tương lai mà không làm hỏng ứng dụng mobile/web đang sử dụng bản cũ.