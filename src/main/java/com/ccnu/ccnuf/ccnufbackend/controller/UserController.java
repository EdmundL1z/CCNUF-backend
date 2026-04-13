package com.ccnu.ccnuf.ccnufbackend.controller;

import com.ccnu.ccnuf.ccnufbackend.dto.LoginDTO;
import com.ccnu.ccnuf.ccnufbackend.dto.RegisterDTO;
import com.ccnu.ccnuf.ccnufbackend.dto.UserDTO;
import com.ccnu.ccnuf.ccnufbackend.model.User;
import com.ccnu.ccnuf.ccnufbackend.service.CasAuthService;
import com.ccnu.ccnuf.ccnufbackend.service.UserService;
import com.ccnu.ccnuf.ccnufbackend.util.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    
    @Autowired
    private CasAuthService casAuthService;
    
    @PostMapping("/verifyStudentId")
    public ResponseEntity<?> verifyStudentId(@RequestBody Map<String, String> request) {
        String studentId = request.get("studentId");
        String password = request.get("password");
        
        if (studentId == null || studentId.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "学号不能为空"));
        }
        if (password == null || password.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "密码不能为空"));
        }
        
        boolean isValid = casAuthService.verifyStudentId(studentId, password);
        if (isValid) {
            return ResponseEntity.ok(Map.of("valid", true, "message", "验证成功"));
        } else {
            return ResponseEntity.ok(Map.of("valid", false, "error", "学号或密码错误"));
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDTO registerDTO) {
        try {
            User user = userService.register(registerDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(userService.convertToDTO(user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        try {
            User user = userService.login(loginDTO);
            String token = TokenUtil.generateToken(user.getId().toString(), user.getNickname());
            Map<String, Object> response = userService.convertToMap(user);
            response.put("token", token);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/info/{userId}")
    public ResponseEntity<?> getUserInfo(@PathVariable Long userId) {
        try {
            User user = userService.getUserById(userId);
            return ResponseEntity.ok(userService.convertToDTO(user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/infoByStudentId/{studentId}")
    public ResponseEntity<?> getUserInfoByStudentId(@PathVariable String studentId) {
        try {
            User user = userService.getUserByStudentId(studentId);
            return ResponseEntity.ok(userService.convertToDTO(user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @PutMapping("/update/{userId}")
    public ResponseEntity<?> updateUser(@PathVariable Long userId, @RequestBody UserDTO userDTO) {
        try {
            User user = userService.updateUser(userId, userDTO);
            return ResponseEntity.ok(userService.convertToDTO(user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/avatar/{userId}")
    public ResponseEntity<?> updateAvatar(@PathVariable Long userId, @RequestBody Map<String, String> request) {
        try {
            String avatarBase64 = request.get("avatar");
            User user = userService.updateAvatar(userId, avatarBase64);
            return ResponseEntity.ok(userService.convertToDTO(user));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/password/{userId}")
    public ResponseEntity<?> changePassword(@PathVariable Long userId, @RequestBody Map<String, String> request) {
        try {
            String oldPassword = request.get("oldPassword");
            String newPassword = request.get("newPassword");
            userService.changePassword(userId, oldPassword, newPassword);
            return ResponseEntity.ok(Map.of("message", "密码修改成功"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
