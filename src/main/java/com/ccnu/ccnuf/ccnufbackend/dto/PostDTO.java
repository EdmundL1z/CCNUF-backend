package com.ccnu.ccnuf.ccnufbackend.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostDTO {
    private Long id;
    private String title;
    private String content;
    private Long userId;
    private String username;
    private String nickname;
    private String category;
    private String images;
    private int likes;
    private int comments;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private boolean isLiked;
}
