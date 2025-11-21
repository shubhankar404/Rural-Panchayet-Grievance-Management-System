package com.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/index", "/user/register", "/admin/register", "/super/admin/register",
                    "/user/login", "/admin/login", "/super/admin/login",
                    "/user/dashboard**", "/user/change-password", "/user/logout","/complaint/register","/admin/dashboard**","/admin/logout",
                    "/admin/change-password","/css/**", "/js/**", "/images/**"
                ).permitAll()
                .requestMatchers("/WEB-INF/jsp/**").permitAll()
                .anyRequest().authenticated()
            )
            .logout(logout -> logout
                .logoutUrl("/user/logout")
                .logoutSuccessUrl("/index")
                .permitAll()
            );

        return http.build();
    }
}
