package com.ccnu.ccnuf.ccnufbackend.service;

import com.ccnu.ccnuf.ccnufbackend.dto.PostDTO;
import com.ccnu.ccnuf.ccnufbackend.model.Post;
import com.ccnu.ccnuf.ccnufbackend.repository.LikeRepository;
import com.ccnu.ccnuf.ccnufbackend.repository.PostRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private LikeRepository likeRepository;
    
    public Post createPost(Post post) {
        post.setId(null);
        return postRepository.save(post);
    }
    
    public List<PostDTO> getPosts(String category, Long userId) {
        List<Post> posts;
        if (category != null && !category.isEmpty()) {
            posts = postRepository.findByCategory(category);
        } else {
            posts = postRepository.findAll();
        }
        
        return posts.stream()
                .map(post -> convertToDTO(post, userId))
                .collect(Collectors.toList());
    }
    
    public List<PostDTO> getPostsByUserId(Long userId) {
        List<Post> posts = postRepository.findByUserId(userId);
        return posts.stream()
                .map(post -> convertToDTO(post, userId))
                .collect(Collectors.toList());
    }
    
    public PostDTO getPostById(Long postId, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
        return convertToDTO(post, userId);
    }
    
    public Post updatePost(Long postId, Post post) {
        Post existingPost = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
        
        existingPost.setTitle(post.getTitle());
        existingPost.setContent(post.getContent());
        existingPost.setCategory(post.getCategory());
        existingPost.setImages(post.getImages());
        
        return postRepository.save(existingPost);
    }
    
    public void deletePost(Long postId, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
        
        if (!post.getUserId().equals(userId)) {
            throw new RuntimeException("无权限删除此帖子");
        }
        
        postRepository.delete(post);
    }
    
    public List<PostDTO> searchPosts(String keyword, Long userId) {
        List<Post> posts = postRepository.findByTitleContainingOrContentContaining(keyword, keyword);
        return posts.stream()
                .map(post -> convertToDTO(post, userId))
                .collect(Collectors.toList());
    }
    
    public PostDTO convertToDTO(Post post) {
        return convertToDTO(post, null);
    }
    
    public PostDTO convertToDTO(Post post, Long userId) {
        PostDTO postDTO = new PostDTO();
        BeanUtils.copyProperties(post, postDTO);
        
        if (post.getNickname() != null && !post.getNickname().isEmpty()) {
            postDTO.setUsername(post.getNickname());
        }
        
        if (userId != null) {
            boolean isLiked = likeRepository.findByUserIdAndPostId(userId, post.getId()).isPresent();
            postDTO.setLiked(isLiked);
        }
        
        return postDTO;
    }
}
