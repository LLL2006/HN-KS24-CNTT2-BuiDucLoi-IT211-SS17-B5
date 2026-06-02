package com.re.ss17b5.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    // Người dùng chỉ được xem profile của chính mình, ADMIN được xem tất cả
    @GetMapping("/users/{userId}/profile")
    @PreAuthorize("hasRole('ADMIN') or @userSecurityService.isCurrentUser(#userId, authentication.name)")
    public String viewProfile(@PathVariable Long userId) {
        return "Thông tin profile của user " + userId;
    }

    // Chỉ ADMIN được quản lý tài khoản
    @DeleteMapping("/admin/users/{userId}")
    @Secured("ROLE_ADMIN")
    public String deleteUser(@PathVariable Long userId) {
        return "Tài khoản user " + userId + " đã bị xóa.";
    }

    // Chỉ ADMIN được xem thống kê
    @GetMapping("/admin/statistics")
    @Secured("ROLE_ADMIN")
    public String viewStatistics() {
        return "Thống kê hệ thống Game Arcade.";
    }
}
