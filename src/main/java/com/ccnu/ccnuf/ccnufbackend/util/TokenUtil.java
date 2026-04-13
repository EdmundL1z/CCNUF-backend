package com.ccnu.ccnuf.ccnufbackend.util;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class TokenUtil {

    private static final String SECRET_KEY = "ccnuf_secret_key_2024";
    private static final long EXPIRE_TIME = 7 * 24 * 60 * 60 * 1000L;

    public static String generateToken(String userId, String nickname) {
        long expireTime = System.currentTimeMillis() + EXPIRE_TIME;
        String data = userId + ":" + nickname + ":" + expireTime;
        String signature = hmacSha256(data);
        return Base64.getEncoder().encodeToString((data + ":" + signature).getBytes(StandardCharsets.UTF_8));
    }

    public static TokenInfo validateToken(String token) {
        try {
            String decoded = new String(Base64.getDecoder().decode(token), StandardCharsets.UTF_8);
            String[] parts = decoded.split(":");
            if (parts.length != 4) {
                return null;
            }

            String userId = parts[0];
            String nickname = parts[1];
            long expireTime = Long.parseLong(parts[2]);
            String signature = parts[3];

            if (System.currentTimeMillis() > expireTime) {
                return null;
            }

            String data = userId + ":" + nickname + ":" + expireTime;
            String expectedSignature = hmacSha256(data);
            if (!signature.equals(expectedSignature)) {
                return null;
            }

            return new TokenInfo(userId, nickname);
        } catch (Exception e) {
            return null;
        }
    }

    private static String hmacSha256(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(secretKey);
            byte[] hmacBytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hmacBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static class TokenInfo {
        private final String userId;
        private final String nickname;

        public TokenInfo(String userId, String nickname) {
            this.userId = userId;
            this.nickname = nickname;
        }

        public String getUserId() {
            return userId;
        }

        public String getNickname() {
            return nickname;
        }
    }
}
