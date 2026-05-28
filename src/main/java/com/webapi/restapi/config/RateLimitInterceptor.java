package com.webapi.restapi.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {
    // Map to store: IP Address -> Request Count
    private final ConcurrentHashMap<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String ipAddress = request.getRemoteAddr();

        requestCounts.putIfAbsent(ipAddress, new AtomicInteger(0));
        int requests = requestCounts.get(ipAddress).incrementAndGet();

        int MAX_REQUESTS_PER_MINUTE = 60;
        if (requests > MAX_REQUESTS_PER_MINUTE) {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("Too many requests. Please try again in a minute.");
            return false;
        }
        return true;
    }

    @Scheduled(fixedRate = 60000)
    public void resetCounts() {
        System.out.println("Resetting Rate Limit counts...");
        requestCounts.clear();
    }

    // In a real app, you would have a Scheduled task to clear this map every 60 seconds
}
