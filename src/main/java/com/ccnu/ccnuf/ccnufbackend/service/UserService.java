package com.ccnu.ccnuf.ccnufbackend.service;

import com.ccnu.ccnuf.ccnufbackend.dto.LoginDTO;
import com.ccnu.ccnuf.ccnufbackend.dto.RegisterDTO;
import com.ccnu.ccnuf.ccnufbackend.dto.UserDTO;
import com.ccnu.ccnuf.ccnufbackend.model.User;
import com.ccnu.ccnuf.ccnufbackend.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public User register(RegisterDTO registerDTO) {
        // 检查学号是否已被注册
        if (registerDTO.getStudentId() == null || registerDTO.getStudentId().isEmpty()) {
            throw new RuntimeException("学号不能为空");
        }
        
        if (userRepository.findByStudentId(registerDTO.getStudentId()).isPresent()) {
            throw new RuntimeException("该学号已绑定账号");
        }
        
        // 创建新用户
        User user = new User();
        user.setStudentId(registerDTO.getStudentId());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setNickname(registerDTO.getNickname() != null ? registerDTO.getNickname() : registerDTO.getStudentId());
        
        return userRepository.save(user);
    }
    
    public User login(LoginDTO loginDTO) {
        // 使用学号登录
        Optional<User> optionalUser = userRepository.findByStudentId(loginDTO.getUsername());
        if (!optionalUser.isPresent()) {
            throw new RuntimeException("学号或密码错误");
        }
        
        User user = optionalUser.get();
        
        // 验证密码
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("学号或密码错误");
        }
        
        return user;
    }
    
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
    
    public User getUserByStudentId(String studentId) {
        return userRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }
    
    public User updateUser(Long userId, UserDTO userDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        if (userDTO.getNickname() != null) {
            user.setNickname(userDTO.getNickname());
        }
        if (userDTO.getAvatar() != null) {
            user.setAvatar(userDTO.getAvatar());
        }
        if (userDTO.getBio() != null) {
            user.setBio(userDTO.getBio());
        }
        
        return userRepository.save(user);
    }

    public User updateAvatar(Long userId, String avatarBase64) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setAvatar(avatarBase64);
        return userRepository.save(user);
    }

    public void changePassword(Long userId, String oldPassword, String newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new RuntimeException("原密码错误");
        }
        
        if (newPassword == null || newPassword.length() < 6) {
            throw new RuntimeException("新密码长度不能少于6位");
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
    
    public UserDTO convertToDTO(User user) {
        UserDTO userDTO = new UserDTO();
        BeanUtils.copyProperties(user, userDTO);
        return userDTO;
    }

    public Map<String, Object> convertToMap(User user) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", user.getId());
        map.put("studentId", user.getStudentId());
        map.put("nickname", user.getNickname());
        map.put("avatar", user.getAvatar());
        map.put("bio", user.getBio());
        map.put("createTime", user.getCreateTime());
        return map;
    }
}
