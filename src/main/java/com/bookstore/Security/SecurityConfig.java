package com.bookstore.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth
            		.requestMatchers(
            		        "/api/register",
            		        "/api/login",
            		        "/swagger-ui/**",
            		        "/v3/api-docs/**")
            		.permitAll()

                    // Only ADMIN can add books
                    .requestMatchers(
                            HttpMethod.POST,
                            "/api/books/**")
                    .hasRole("ADMIN")

                    // Only ADMIN can update books
                    .requestMatchers(
                            HttpMethod.PUT,
                            "/api/books/**")
                    .hasRole("ADMIN")

                    // Only ADMIN can delete books
                    .requestMatchers(
                            HttpMethod.DELETE,
                            "/api/books/**")
                    .hasRole("ADMIN")

                    // ADMIN and CUSTOMER can view books
                    .requestMatchers(
                            HttpMethod.GET,
                            "/api/books/**")
                    .hasAnyRole(
                            "ADMIN",
                            "CUSTOMER")

                    // CUSTOMER can place orders
                    .requestMatchers(
                            HttpMethod.POST,
                            "/api/orders/**")
                    .hasRole("CUSTOMER")

                    // ADMIN and CUSTOMER can view orders
                    .requestMatchers(
                            HttpMethod.GET,
                            "/api/orders/**")
                    .hasAnyRole(
                            "ADMIN",
                            "CUSTOMER")

                    // Only ADMIN can update order status
                    .requestMatchers(
                            HttpMethod.PUT,
                            "/api/orders/**")
                    .hasRole("ADMIN")

                    // Any other request requires login
                    .anyRequest()
                    .authenticated())

            .addFilterBefore(
                    jwtAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}