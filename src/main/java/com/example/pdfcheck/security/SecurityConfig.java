package com.example.pdfcheck.security;

import org.springframework.context.annotation.*;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;

@Configuration

public class SecurityConfig {

@Bean

SecurityFilterChain security(

HttpSecurity http

)throws Exception{

http

.csrf(
c->c.disable()
)

.authorizeHttpRequests(

a->a

.requestMatchers(
"/auth/**"
)

.permitAll()

.anyRequest()

.authenticated()

);

return http.build();

}

}