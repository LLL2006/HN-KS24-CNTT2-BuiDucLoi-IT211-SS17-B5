package com.re.ss17b5.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GameController {

    // PLAYER, MODERATOR, ADMIN đều được chơi game
    @PostMapping("/player/games/{gameId}/play")
    @PreAuthorize("hasAnyRole('PLAYER', 'GAME_MODERATOR', 'ADMIN')")
    public String playGame(@PathVariable Long gameId) {
        return "Người dùng đã bắt đầu chơi game có id = " + gameId;
    }

    // PreAuthorize phức tạp 1:
    // Chỉ được mua vật phẩm cho chính tài khoản của mình, hoặc ADMIN được phép thao tác
    @PostMapping("/player/users/{userId}/items/{itemId}/buy")
    @PreAuthorize("hasRole('ADMIN') or @userSecurityService.isCurrentUser(#userId, authentication.name)")
    public String buyItem(@PathVariable Long userId,
                          @PathVariable Long itemId) {
        return "User " + userId + " đã mua vật phẩm " + itemId;
    }

    // PreAuthorize phức tạp 2:
    // Chỉ chủ bình luận hoặc MODERATOR/ADMIN được xóa bình luận
    @DeleteMapping("/comments/{commentId}")
    @PreAuthorize("hasAnyRole('GAME_MODERATOR', 'ADMIN') or @commentSecurityService.isCommentOwner(#commentId, authentication.name)")
    public String deleteComment(@PathVariable Long commentId) {
        return "Bình luận " + commentId + " đã được xóa.";
    }

    // Secured đơn giản 1:
    // MODERATOR hoặc ADMIN được chỉnh sửa game
    @PutMapping("/moderator/games/{gameId}")
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String updateGame(@PathVariable Long gameId) {
        return "Game " + gameId + " đã được cập nhật.";
    }

    // Secured đơn giản 2:
    // MODERATOR hoặc ADMIN được xóa game
    @DeleteMapping("/moderator/games/{gameId}")
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String deleteGame(@PathVariable Long gameId) {
        return "Game " + gameId + " đã được xóa.";
    }
}
