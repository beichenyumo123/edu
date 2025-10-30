package com.db.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射本地图片目录到 /images 路径
        registry.addResourceHandler("/files/**")  // HTTP访问路径
                .addResourceLocations("file:M:/File/");  // 本地实际路径（注意末尾的斜杠）
    }
}
