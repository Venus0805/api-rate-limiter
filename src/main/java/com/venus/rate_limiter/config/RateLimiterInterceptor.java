package com.venus.rate_limiter.config;

import com.venus.rate_limiter.service.RedisRateLimiterService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.HandlerInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class RateLimiterInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(RateLimiterInterceptor.class);

    @Autowired
    private RedisRateLimiterService rateLimiterService;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String clientIp = request.getRemoteAddr();

        boolean allowed = rateLimiterService.allowRequest(clientIp);

        logger.info("Request from IP: {} | Allowed: {}", clientIp, allowed);

        if (!allowed) {
            response.setStatus(429);
            response.setContentType("application/json");

            String jsonResponse = """
            {
                "timestamp": "%s",
                "status": 429,
                "error": "Too Many Requests",
                "message": "Rate limit exceeded. Try again later.",
                "path": "%s"
            }
            """.formatted(
                    java.time.LocalDateTime.now(),
                    request.getRequestURI()
            );

            response.getWriter().write(jsonResponse);
            return false;
        }
        return true;
    }
}