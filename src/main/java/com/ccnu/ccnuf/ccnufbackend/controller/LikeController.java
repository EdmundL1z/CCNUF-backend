package com.ccnu.ccnuf.ccnufbackend.controller;

import com.ccnu.ccnuf.ccnufbackend.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/like")
public class LikeController {
    @Autowired
    private LikeService likeService;
    
    @PostMapping("")
    public ResponseEntity<?> like(@RequestParam Long userId, @RequestParam Long postId) {
        try {
            likeService.like(userId, postId);
            return ResponseEntity.ok(Map.of("message", "点赞成功"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @DeleteMapping("")
    public ResponseEntity<?> unlike(@RequestParam Long userId, @RequestParam Long postId) {
        try {
            likeService.unlike(userId, postId);
            return ResponseEntity.ok(Map.of("message", "取消点赞成功"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("")
    public ResponseEntity<?> isLiked(@RequestParam Long userId, @RequestParam Long postId) {
        boolean liked = likeService.isLiked(userId, postId);
        return ResponseEntity.ok(Map.of("isLiked", liked));
    }
    
    @GetMapping("/list/{userId}")
    public ResponseEntity<?> getLikesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(likeService.getLikesByUserId(userId));
    }
}
