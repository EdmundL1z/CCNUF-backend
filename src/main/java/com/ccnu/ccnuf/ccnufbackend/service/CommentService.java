package com.ccnu.ccnuf.ccnufbackend.service;

import com.ccnu.ccnuf.ccnufbackend.dto.CommentDTO;
import com.ccnu.ccnuf.ccnufbackend.model.Comment;
import com.ccnu.ccnuf.ccnufbackend.repository.CommentRepository;
import com.ccnu.ccnuf.ccnufbackend.repository.PostRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {
    @Autowired
    private CommentRepository commentRepository;
    
    @Autowired
    private PostRepository postRepository;
    
    public Comment addComment(Comment comment) {
        // 检查帖子是否存在
        postRepository.findById(comment.getPostId())
                .orElseThrow(() -> new RuntimeException("帖子不存在"));
        
        // 设置id为null，让数据库自动生成
        comment.setId(null);
        
        // 添加评论
        Comment savedComment = commentRepository.save(comment);
        
        // 更新帖子的评论数
        updatePostCommentCount(comment.getPostId());
        
        return savedComment;
    }
    
    public List<CommentDTO> getCommentsByPostId(Long postId) {
        List<Comment> comments = commentRepository.findByPostId(postId);
        return comments.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("评论不存在"));
        
        Long postId = comment.getPostId();
        commentRepository.delete(comment);
        
        // 更新帖子的评论数
        updatePostCommentCount(postId);
    }
    
    private void updatePostCommentCount(Long postId) {
        int commentCount = commentRepository.findByPostId(postId).size();
        postRepository.findById(postId).ifPresent(post -> {
            post.setComments(commentCount);
            postRepository.save(post);
        });
    }
    
    public CommentDTO convertToDTO(Comment comment) {
        CommentDTO commentDTO = new CommentDTO();
        BeanUtils.copyProperties(comment, commentDTO);
        
        if (comment.getNickname() != null && !comment.getNickname().isEmpty()) {
            commentDTO.setUsername(comment.getNickname());
        }
        
        return commentDTO;
    }
}
