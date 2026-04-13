package com.ccnu.ccnuf.ccnufbackend.service;

import com.ccnu.ccnuf.ccnufbackend.model.Like;
import com.ccnu.ccnuf.ccnufbackend.model.Post;
import com.ccnu.ccnuf.ccnufbackend.repository.LikeRepository;
import com.ccnu.ccnuf.ccnufbackend.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikeService {
    @Autowired
    private LikeRepository likeRepository;
    
    @Autowired
    private PostRepository postRepository;
    
    public void like(Long userId, Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
        
        if (likeRepository.findByUserIdAndPostId(userId, postId).isPresent()) {
            throw new RuntimeException("已经点赞过该帖子");
        }
        
        Like like = new Like();
        like.setUserId(userId);
        like.setPostId(postId);
        likeRepository.save(like);
        
        post.setLikes(post.getLikes() + 1);
        postRepository.save(post);
    }
    
    public void unlike(Long userId, Long postId) {
        Like like = likeRepository.findByUserIdAndPostId(userId, postId)
                .orElseThrow(() -> new RuntimeException("未点赞该帖子"));
        likeRepository.delete(like);
        
        Post post = postRepository.findById(postId).orElse(null);
        if (post != null && post.getLikes() > 0) {
            post.setLikes(post.getLikes() - 1);
            postRepository.save(post);
        }
    }
    
    public boolean isLiked(Long userId, Long postId) {
        return likeRepository.findByUserIdAndPostId(userId, postId).isPresent();
    }
    
    public List<Like> getLikesByUserId(Long userId) {
        return likeRepository.findByUserId(userId);
    }
}
