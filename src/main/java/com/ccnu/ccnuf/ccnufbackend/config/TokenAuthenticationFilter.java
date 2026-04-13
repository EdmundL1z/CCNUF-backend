package com.ccnu.ccnuf.ccnufbackend.config;

import com.ccnu.ccnuf.ccnufbackend.util.TokenUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TokenAuthenticationFilter extends OncePerRequestFilter {

    private static final String TOKEN_HEADER = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader(TOKEN_HEADER);

        if (authHeader != null && authHeader.startsWith(TOKEN_PREFIX)) {
            String token = authHeader.substring(TOKEN_PREFIX.length());
            TokenUtil.TokenInfo tokenInfo = TokenUtil.validateToken(token);

            if (tokenInfo != null) {
                request.setAttribute("userId", Long.parseLong(tokenInfo.getUserId()));
                request.setAttribute("nickname", tokenInfo.getNickname());
            }
        }

        filterChain.doFilter(request, response);
    }
}
