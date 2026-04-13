package com.ccnu.ccnuf.ccnufbackend.repository;

import com.ccnu.ccnuf.ccnufbackend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByCategory(String category);
    List<Post> findByUserId(Long userId);
    List<Post> findByTitleContainingOrContentContaining(String title, String content);
}
