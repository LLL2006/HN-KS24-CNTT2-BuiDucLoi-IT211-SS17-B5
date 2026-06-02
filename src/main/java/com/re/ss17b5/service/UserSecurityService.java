package com.re.ss17b5.service;

import org.springframework.stereotype.Service;

@Service("userSecurityService")
public class UserSecurityService {

    public boolean isCurrentUser(Long userId, String username) {
        // Demo đơn giản.
        // Thực tế sẽ query database để kiểm tra userId có thuộc username không.
        return username.equals("player" + userId);
    }
}
