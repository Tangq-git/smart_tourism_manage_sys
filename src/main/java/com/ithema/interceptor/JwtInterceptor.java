package com.ithema.interceptor;

import com.ithema.util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        String token = request.getHeader("token");

        if (token == null || token.isEmpty()) {

            response.setStatus(401);

            return false;
        }

        try {

            Claims claims = JwtUtil.parseToken(token);

            request.setAttribute(
                    "claims",
                    claims
            );

            return true;

        } catch (Exception e) {

            response.setStatus(401);

            return false;
        }
    }
}