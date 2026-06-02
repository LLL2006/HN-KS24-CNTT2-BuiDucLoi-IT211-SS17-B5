Với hệ thống Game Arcade, nên kết hợp cả phân quyền theo URL và phân quyền cấp phương thức.

Trong SecurityConfig, ta dùng requestMatchers để chặn theo nhóm API lớn. Ví dụ /admin/** chỉ cho ADMIN, /moderator/** cho GAME_MODERATOR hoặc ADMIN, còn các API như chơi game, mua vật phẩm, bình luận thì chỉ cần người dùng đã đăng nhập. Cách này giúp bảo vệ tổng quát ngay từ tầng filter, request chưa đủ quyền sẽ bị chặn sớm trước khi vào controller.

Tuy nhiên, requestMatchers chưa đủ trong các nghiệp vụ chi tiết. Ví dụ: người chơi chỉ được sửa bình luận của chính mình, hoặc chỉ được mua vật phẩm cho tài khoản của mình. Những trường hợp này phụ thuộc vào dữ liệu đầu vào như userId, commentId, gameId, nên cần dùng @PreAuthorize với SpEL để gọi service kiểm tra logic. @PreAuthorize linh hoạt hơn vì có thể viết điều kiện như authentication.name == username hoặc gọi @userSecurityService.isOwner(...).

Ngoài ra, với các quyền đơn giản chỉ phụ thuộc role, có thể dùng @Secured. Ví dụ @Secured("ROLE_ADMIN") cho API xem thống kê hệ thống hoặc @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"}) cho API xóa game. @Secured dễ đọc nhưng không mạnh bằng @PreAuthorize.

Vì vậy, chiến lược tối ưu là: dùng SecurityConfig để bảo vệ theo nhóm URL lớn, dùng @Secured cho role đơn giản, và dùng @PreAuthorize cho logic phức tạp phụ thuộc dữ liệu.