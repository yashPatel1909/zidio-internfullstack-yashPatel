package com.zidio.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import  com.zidio.exception.JwtAccessDeniedHandler;
import com.zidio.exception.JwtAuthenticationEntryPoint;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


	    @Autowired
	    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

	    @Autowired
	    private JwtAccessDeniedHandler jwtAccessDeniedHandler;

	
	 @Autowired
	 private JwtAuthenticationFilter jwtFilter;

	 
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) 
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
//                    "/api/auth/**",
                    "/api/auth/register",
                    "/api/auth/login",
                    "/api/auth/verify",
                    "/api/students/**",
                    "/api/recruiters/**",
                    "/api/jobPosts/**",
                    "/api/applications/**",
                    "/api/admins/**",
                    "/api/notify/**",
                    "/api/upload/**",
                    "/api/analystics/**",
                    "/api/payments/**",
                    "/api/subscription/**",
                    "/api/user_subscrptions_status/**",
                    "/eureka/**",
                    "/error"   
                ).permitAll()
                .anyRequest().authenticated()  // everything else requires JWT
            )
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint(jwtAuthenticationEntryPoint)  // invalid/missing/expired token
                    .accessDeniedHandler(jwtAccessDeniedHandler)            // forbidden (no role access)
                )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        // register our custom JWT filter


        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}



