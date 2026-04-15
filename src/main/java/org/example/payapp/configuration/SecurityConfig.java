package org.example.payapp.configuration;

import org.example.payapp.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public JwtFilter jwtFilter() {
        return new JwtFilter();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                //  Disable CSRF (for APIs)
                .csrf(csrf -> csrf.disable())

                //  ADD THIS (DO NOT REMOVE ANYTHING)
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())

                // ADD THIS LINE (IMPORTANT FIX)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                //  Authorization rules
                .authorizeHttpRequests(auth -> auth
                        //  Public APIs (NO TOKEN REQUIRED)
                        .requestMatchers(
                                "/api/register",
                                "/api/login",
                                "/api/login/mobile",
                                "/api/verify-otp"
                        ).permitAll()

                        //  All other APIs require token
                        .anyRequest().authenticated()
                )

                //  Add JWT filter before Spring Security
                .addFilterBefore(jwtFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}