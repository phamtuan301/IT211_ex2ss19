1. Lỗ hổng Hardcoded Secret Key

Trong đoạn mã:

private static final String HARDCODED_SECRET_KEY =
"ThisIsAVerySecretKeyButItsHardcodedAndTooShort";

Secret Key được ghi trực tiếp trong source code.

Tại sao nguy hiểm?

Khi kẻ tấn công lấy được:

Source code từ GitHub/GitLab.
File .jar và thực hiện decompile.
Memory dump của ứng dụng.
Nhật ký (log) hoặc file cấu hình bị lộ.

thì họ sẽ biết chính xác Secret Key dùng để ký JWT.

Khi đã có Secret Key, kẻ tấn công có thể:

String forgedToken = Jwts.builder()
.setSubject("admin")
.signWith(realSecretKey, SignatureAlgorithm.HS256)
.compact();

Tạo JWT giả mạo nhưng vẫn có chữ ký hợp lệ.

Hậu quả
Mạo danh Admin.
Truy cập dữ liệu khách hàng.
Thực hiện giao dịch chứng khoán trái phép.
Thay đổi thông tin tài khoản.
Leo thang đặc quyền (Privilege Escalation).
2. Lỗ hổng Access Token sống quá lâu

Trong code:

private static final long ACCESS_TOKEN_EXPIRATION_DAYS = 30;

Token có hiệu lực:

30 ngày = 720 giờ
Tại sao nguy hiểm?

Nếu token bị đánh cắp từ:

XSS
Malware
Thiết bị bị mất
Log bị lộ

thì hacker có thể sử dụng token đó trong suốt 30 ngày.

Ví dụ:

Ngày 01/01:
Token bị đánh cắp

Ngày 15/01:
Token vẫn hoạt động

Ngày 30/01:
Token vẫn hoạt động
Hậu quả
Duy trì truy cập trái phép trong thời gian dài.
Khó phát hiện và ngăn chặn.
Gia tăng thiệt hại khi bị tấn công.