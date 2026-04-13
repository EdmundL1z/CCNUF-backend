package com.ccnu.ccnuf.ccnufbackend.controller;

import com.ccnu.ccnuf.ccnufbackend.repository.CommentRepository;
import com.ccnu.ccnuf.ccnufbackend.repository.LikeRepository;
import com.ccnu.ccnuf.ccnufbackend.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private LikeRepository likeRepository;
    
    @DeleteMapping("/clear-data")
    public ResponseEntity<?> clearAllData() {
        try {
            commentRepository.deleteAll();
            likeRepository.deleteAll();
            postRepository.deleteAll();
            return ResponseEntity.ok(Map.of("message", "所有数据已清除"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
