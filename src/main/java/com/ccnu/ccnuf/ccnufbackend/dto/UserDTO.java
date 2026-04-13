package com.ccnu.ccnuf.ccnufbackend.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String studentId;
    private String nickname;
    private String avatar;
    private String bio;
}
