package com.nidhiya.chatstore.security;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ApiKeyAndRateLimitFilter extends OncePerRequestFilter {

    private final String expectedApiKey;
    private final int capacity;
    private final int refillPerMinute;

	/*
	 * private final ConcurrentHashMap<String, Bucket> buckets = new
	 * ConcurrentHashMap<>();
	 */

    public ApiKeyAndRateLimitFilter(
            @Value("${security.apiKey}") String expectedApiKey,
            @Value("${ratelimit.capacity:100}") int capacity,
            @Value("${ratelimit.refillPerMinute:100}") int refillPerMinute) {
        this.expectedApiKey = expectedApiKey;
        this.capacity = capacity;
        this.refillPerMinute = refillPerMinute;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();
        if (path.startsWith("/actuator/health") || path.startsWith("/v3/api-docs") || path.startsWith("/swagger-ui")) {
            filterChain.doFilter(request, response);
            return;
        }

        String apiKey = request.getHeader("X-API-KEY");
        if (!StringUtils.hasText(expectedApiKey) || !expectedApiKey.equals(apiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized: invalid API key");
            return;
        }

		/*
		 * Bucket bucket = buckets.computeIfAbsent(apiKey, k -> Bucket.builder()
		 * .addLimit(Bandwidth.classic(capacity, Refill.greedy(refillPerMinute,
		 * Duration.ofMinutes(1)))) .build());
		 * 
		 * if (!bucket.tryConsume(1)) { response.setStatus(429);
		 * response.getWriter().write("Too Many Requests"); return; }
		 */

        filterChain.doFilter(request, response);
    }
}
