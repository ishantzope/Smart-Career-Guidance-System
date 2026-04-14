package com.guidance.career.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:/login.html");
        
        registry.addViewController("/login").setViewName("forward:/login.html");
        registry.addViewController("/signup").setViewName("forward:/signup.html");
        registry.addViewController("/dashboard").setViewName("forward:/career_options.html");
        registry.addViewController("/main-dashboard").setViewName("forward:/main_dashboard.html");
        registry.addViewController("/questions").setViewName("forward:/questions.html");
        registry.addViewController("/result").setViewName("forward:/result.html");
        registry.addViewController("/profile").setViewName("forward:/profile.html");
        registry.addViewController("/admin").setViewName("forward:/admin_login.html");
        registry.addViewController("/admin-dashboard").setViewName("forward:/admin_dashboard.html");

        // Fallbacks for cached redirects
        registry.addRedirectViewController("/signin.html", "/login.html");
        registry.addRedirectViewController("/signin", "/login");
    }
}
