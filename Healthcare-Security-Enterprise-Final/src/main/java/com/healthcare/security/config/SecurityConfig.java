package com.healthcare.security.config;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
@Bean
SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
http.csrf(csrf->csrf.disable())
.authorizeHttpRequests(auth->auth
.requestMatchers("/api/auth/**").permitAll()
.requestMatchers("/api/admin/**").hasRole("ADMIN")
.requestMatchers("/api/patients/**").hasAnyRole("DOCTOR","ADMIN")
.anyRequest().authenticated())
.oauth2ResourceServer(oauth->oauth.jwt());
return http.build();
}}