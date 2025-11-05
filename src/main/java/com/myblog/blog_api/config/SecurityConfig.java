package com.myblog.blog_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Tells Spring this is a configuration file
@EnableWebSecurity // Enables web security
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        // This is the important part
        http
            .csrf(csrf -> csrf.disable()) // 1. Disables CSRF protection
            .authorizeHttpRequests(authorize -> authorize
                .anyRequest().authenticated() // 2. All requests must be authenticated
            )
            .httpBasic(withDefaults()); // 3. We are using HTTP Basic Auth

        return http.build();
    }
}