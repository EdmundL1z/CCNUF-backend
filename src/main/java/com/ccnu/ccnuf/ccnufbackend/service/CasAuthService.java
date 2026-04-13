package com.ccnu.ccnuf.ccnufbackend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.regex.*;
import java.util.*;

@Service
public class CasAuthService {
    
    public boolean verifyStudentId(String studentId, String password) {
        try {
            Map<String, String> params = makePreflightRequest();
            if (params == null) {
                return false;
            }
            return makeLoginRequest(studentId, password, params);
        } catch (Exception e) {
            System.out.println("CAS验证失败: " + e.getMessage());
            return false;
        }
    }
    
    private Map<String, String> makePreflightRequest() {
        try {
            RestTemplate client = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<String> entity = new HttpEntity<>(headers);
            
            ResponseEntity<String> response = client.exchange(
                "https://account.ccnu.edu.cn/cas/login",
                HttpMethod.GET,
                entity,
                String.class
            );
            
            String body = response.getBody();
            if (body == null) return null;
            
            Map<String, String> params = new HashMap<>();
            
            Pattern ltPattern = Pattern.compile("name=\"lt\".+value=\"(.+?)\"");
            Pattern execPattern = Pattern.compile("name=\"execution\".+value=\"(.+?)\"");
            Pattern eventPattern = Pattern.compile("name=\"_eventId\".+value=\"(.+?)\"");
            
            Matcher ltMatcher = ltPattern.matcher(body);
            Matcher execMatcher = execPattern.matcher(body);
            Matcher eventMatcher = eventPattern.matcher(body);
            
            if (ltMatcher.find()) {
                params.put("lt", ltMatcher.group(1));
            } else {
                return null;
            }
            
            if (execMatcher.find()) {
                params.put("execution", execMatcher.group(1));
            } else {
                return null;
            }
            
            if (eventMatcher.find()) {
                params.put("_eventId", eventMatcher.group(1));
            } else {
                return null;
            }
            
            return params;
        } catch (Exception e) {
            System.out.println("预请求失败: " + e.getMessage());
            return null;
        }
    }
    
    private boolean makeLoginRequest(String studentId, String password, Map<String, String> params) {
        try {
            RestTemplate client = new RestTemplate();
            
            String url = "https://account.ccnu.edu.cn/cas/login";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            
            String body = "username=" + studentId + 
                         "&password=" + password + 
                         "&lt=" + params.get("lt") + 
                         "&execution=" + params.get("execution") + 
                         "&_eventId=" + params.get("_eventId") + 
                         "&submit=LOGIN";
            
            HttpEntity<String> entity = new HttpEntity<>(body, headers);
            
            ResponseEntity<String> response = client.exchange(
                url,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            int statusCode = response.getStatusCode().value();
            
            if (statusCode == 302 || statusCode == 303) {
                return true;
            }
            
            String responseBody = response.getBody();
            if (responseBody == null) return false;
            
            return responseBody.contains("class=\"success\"") || 
                   responseBody.contains("登录成功") ||
                   !responseBody.contains("密码错误") &&
                   !responseBody.contains("用户名或密码");
        } catch (Exception e) {
            System.out.println("登录请求失败: " + e.getMessage());
            return false;
        }
    }
}
