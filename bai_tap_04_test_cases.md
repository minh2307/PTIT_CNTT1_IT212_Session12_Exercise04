# BẢNG MẪU THIẾT KẾ TEST CASES API eKYC
## TÍNH NĂNG: ĐĂNG KÝ MỞ TÀI KHOẢN CƠ BẢN
**Tài liệu tham chiếu:** SRS v1.0 - Module 1 (Đăng ký tài khoản)  

---

### Bảng chi tiết kịch bản kiểm thử (Test Cases)

| TC-ID | Tên Kịch Bản | Trường Kiểm Tra | Dữ Liệu Đầu Vào (Request Payload) | Kết Quả Mong Đợi (Expected Response & HTTP Code) | Ghi chú / Phương pháp |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | Đăng ký thành công (Happy Path) | Toàn bộ các trường | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 201 Created**<br>`{ "accountId": 1, "accountNumber": "9700XXXXXX", "status": "ACTIVE" }` | Phân vùng tương đương (Hợp lệ) |
| **TC-02** | Lỗi họ tên trống | `fullName` | `{ "fullName": "", "phone": "0912345678", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Họ và tên không được để trống" }` | Giá trị biên (Trống) |
| **TC-03** | Lỗi SĐT trống | `phone` | `{ "fullName": "Nguyễn Văn An", "phone": "", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số điện thoại không được để trống" }` | Giá trị biên (Trống) |
| **TC-04** | Lỗi SĐT sai định dạng quốc gia | `phone` | `{ "fullName": "Nguyễn Văn An", "phone": "0123456789", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số điện thoại không đúng định dạng Việt Nam" }` | Phân vùng tương đương (Sai đầu số di động VN) |
| **TC-05** | Lỗi SĐT chứa chữ cái | `phone` | `{ "fullName": "Nguyễn Văn An", "phone": "091234567a", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số điện thoại không đúng định dạng Việt Nam" }` | Phân vùng tương đương (Có chữ) |
| **TC-06** | Lỗi SĐT quá ngắn | `phone` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số điện thoại không đúng định dạng Việt Nam" }` | Phân tích biên (7 số) |
| **TC-07** | Lỗi SĐT quá dài | `phone` | `{ "fullName": "Nguyễn Văn An", "phone": "091234567890", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số điện thoại không đúng định dạng Việt Nam" }` | Phân tích biên (12 số) |
| **TC-08** | Lỗi Email trống | `email` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Email không được để trống" }` | Giá trị biên (Trống) |
| **TC-09** | Lỗi Email sai định dạng `@` | `email` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "annvgmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Email không đúng định dạng" }` | Phân vùng tương đương (Không có @) |
| **TC-10** | Lỗi Email thiếu tên miền | `email` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "annv@", "citizenId": "037202012345" }` | **HTTP 400 Bad Request**<br>`{ "message": "Email không đúng định dạng" }` | Phân vùng tương đương (Thiếu domain) |
| **TC-11** | Lỗi Số CCCD trống | `citizenId` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "annv@gmail.com", "citizenId": "" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số CCCD không được để trống" }` | Giá trị biên (Trống) |
| **TC-12** | Lỗi Số CCCD chứa chữ | `citizenId` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "annv@gmail.com", "citizenId": "03720201234a" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số CCCD phải bao gồm đúng 12 chữ số" }` | Phân vùng tương đương (Chứa ký tự chữ) |
| **TC-13** | Lỗi Số CCCD quá ngắn | `citizenId` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "annv@gmail.com", "citizenId": "037202012" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số CCCD phải bao gồm đúng 12 chữ số" }` | Phân tích biên (9 số) |
| **TC-14** | Lỗi Số CCCD quá dài | `citizenId` | `{ "fullName": "Nguyễn Văn An", "phone": "0912345678", "email": "annv@gmail.com", "citizenId": "0372020123456" }` | **HTTP 400 Bad Request**<br>`{ "message": "Số CCCD phải bao gồm đúng 12 chữ số" }` | Phân tích biên (13 số) |
| **TC-15** | Lỗi trùng Số điện thoại đã có | `phone` | `{ "fullName": "Trần Thị Bình", "phone": "0912345678", "email": "binhtt@gmail.com", "citizenId": "038202012345" }` | **HTTP 400 Bad Request** / **500 Server Error**<br>`{ "message": "Số điện thoại này đã tồn tại trên hệ thống!" }` | Nghiệp vụ kiểm tra trùng lặp (SĐT trùng) |
| **TC-16** | Lỗi trùng Số CCCD đã có | `citizenId` | `{ "fullName": "Trần Thị Bình", "phone": "0987654321", "email": "binhtt@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request** / **500 Server Error**<br>`{ "message": "Số CCCD này đã được đăng ký tài khoản trước đó!" }` | Nghiệp vụ kiểm tra trùng lặp (CCCD trùng) |
| **TC-17** | Lỗi chuỗi ký tự đặc biệt trong họ tên | `fullName` | `{ "fullName": "Ngu$$yen Van @n", "phone": "0912345678", "email": "annv@gmail.com", "citizenId": "037202012345" }` | **HTTP 400 Bad Request** | Kiểm tra injection hoặc chuẩn hóa định dạng chữ |
| **TC-18** | Đăng ký thành công tên cực dài | `fullName` | `{ "fullName": "Nguyễn Hoàng Hùng Vương Trịnh Nguyễn Công Anh", "phone": "0977112233", "email": "anhnh@gmail.com", "citizenId": "037202099999" }` | **HTTP 201 Created** | Phân tích biên (Tên dài hợp lệ) |
