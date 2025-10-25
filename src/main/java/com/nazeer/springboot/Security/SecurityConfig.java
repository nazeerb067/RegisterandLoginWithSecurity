package com.nazeer.springboot.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Password encoder bean
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Expose AuthenticationManager bean for manual authentication
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    // Security filter chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // For REST APIs using JSON, CSRF can be disabled. For form login with Thymeleaf, enable CSRF
            .csrf(csrf -> csrf.disable())  

            // URL access rules
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/register/create", 
                                 "/api/register/verify-otp", 
                                 "/api/register/resend-otp", 
                                 
                                 "/api/login/**").permitAll() // public endpoints
                .requestMatchers("/manager/**").hasRole("MANAGER")
                .requestMatchers("/user/**").hasRole("USER")
                .anyRequest().authenticated() // all others require auth
            )

            // Custom login page configuration
            .formLogin(form -> form
                .loginPage("/api/login/loginpage")            // your login page (GET)
                .loginProcessingUrl("/api/login/loginUser")   // POST from login form
                .defaultSuccessUrl("/api/login/dashboard")    // redirect after login
                .permitAll()
            )

            // Logout configuration
            .logout(logout -> logout
                .logoutUrl("/api/login/logout")
                .logoutSuccessUrl("/api/login/loginpage")
                .permitAll()
            );

        return http.build();
    }
}
