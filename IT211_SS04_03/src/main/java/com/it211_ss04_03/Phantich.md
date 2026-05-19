Phần 1 - Lý thuyết
1. Phân tích tình huống
   Tình huống A (Xem chi tiết phim): Sử dụng @PathVariable. Giá trị M001 đóng vai trò là một định danh duy nhất (ID) đại diện trực tiếp cho một thực thể tài nguyên cụ thể.
   Tình huống B (Lọc theo thể loại): Sử dụng @RequestParam. Giá trị Sci-Fi đóng vai trò là một tiêu chí lọc (filter), áp dụng lên một tập hợp danh sách phim có sẵn.
2. So sánh @PathVariable và @RequestParam
   Tiêu chí	@PathVariable	                                                            @RequestParam
   Vị trí              trên URL	                                                Nằm trực tiếp trong cấu trúc đường dẫn URI (ví dụ: /movies/{movieId}).	Nằm sau dấu chấm hỏi ? dưới dạng cặp key-value (ví dụ: ?genre=Sci-Fi).
   Mục đích sử dụng	Xác định hoặc định danh duy nhất một tài nguyên cụ thể. 	Lọc, tìm kiếm, sắp xếp hoặc phân trang cho tập hợp tài nguyên.
   Tính bắt buộc	    Mặc định là bắt buộc (phải có giá trị trên URL đường dẫn).	Có thể cấu hình tùy chọn (required = false) hoặc gán giá trị mặc định.
   Ví dụ thực tế	    Lấy thông tin tài khoản: /users/99	                           Tìm kiếm bài viết: /posts?keyword=java
3. Tại sao không thể hoán đổi cho nhau?
   Về mặt chuẩn RESTful: Định danh tài nguyên phải nằm trong đường dẫn của URI để thể hiện cấu trúc phân cấp rõ ràng. Nếu đổi Tình huống A thành /movies?id=M001, URL sẽ mất đi tính tường minh về mặt tài nguyên sở hữu.
   Về mặt mở rộng và linh hoạt: Nếu đổi Tình huống B thành /movies/Sci-Fi, người đọc API sẽ hiểu lầm Sci-Fi là ID của một bộ phim. Đồng thời, nếu sau này cần lọc thêm nhiều tiêu chí (ví dụ: vừa lọc theo thể loại, vừa lọc theo năm phát hành), việc sử dụng @PathVariable sẽ làm sụp đổ cấu trúc URL, trong khi @RequestParam giải quyết rất dễ dàng: ?genre=Sci-Fi&year=2024.