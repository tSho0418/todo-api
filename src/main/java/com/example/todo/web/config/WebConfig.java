package com.example.todo.web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // すべてのAPIパスに適用
                .allowedOrigins("http://localhost:3000") // Next.jsなどのフロントエンドのURL
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // 許可するメソッド
                .allowedHeaders("*") // すべてのヘッダーを許可
                .allowCredentials(true); // クッキーなどの認証情報を許可する場合
    }
}