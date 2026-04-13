package com.ccnu.ccnuf.ccnufbackend.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommentDTO {
    private Long id;
    private Long postId;
    private Long userId;
    private String username;
    private String nickname;
    private String content;
    private LocalDateTime createTime;
}
