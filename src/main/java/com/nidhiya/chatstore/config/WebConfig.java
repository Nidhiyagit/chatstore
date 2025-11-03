package com.nidhiya.chatstore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import com.nidhiya.chatstore.security.ApiKeyAndRateLimitFilter;

import java.util.Arrays;

@Configuration
public class WebConfig {

    @Bean
    public FilterRegistrationBean<ApiKeyAndRateLimitFilter> apiKeyFilter(ApiKeyAndRateLimitFilter filter) {
        FilterRegistrationBean<ApiKeyAndRateLimitFilter> frb = new FilterRegistrationBean<>();
        frb.setFilter(filter);
        frb.addUrlPatterns("/*");
        frb.setOrder(1);
        return frb;
    }

    @Bean
    public FilterRegistrationBean<CorsFilter> corsFilter(@Value("${cors.allowedOrigins:*}") String allowedOrigins) {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(Arrays.asList(allowedOrigins.split(",")));
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setAllowCredentials(false);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        FilterRegistrationBean<CorsFilter> bean = new FilterRegistrationBean<>(new CorsFilter(source));
        bean.setOrder(0);
        return bean;
    }
}
