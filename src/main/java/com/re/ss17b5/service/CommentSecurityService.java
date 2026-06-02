package com.re.ss17b5.service;


import org.springframework.stereotype.Service;

@Service("commentSecurityService")
public class CommentSecurityService {

    public boolean isCommentOwner(Long commentId, String username) {
        // Demo đơn giản.
        // Thực tế sẽ query database để lấy người tạo comment.
        return username.equals("player1");
    }
}
