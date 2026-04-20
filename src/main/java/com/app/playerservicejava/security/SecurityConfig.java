package com.app.playerservicejava.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(auth -> auth
            .requestMatchers("/auth/**", "/public/**").permitAll()   // Allow login & public APIs
            .requestMatchers("/admin/**").hasRole("MANAGER")
            .requestMatchers("/v1/players/**").hasAnyRole("MANAGER", "COACH",  "SCOUT")
            .anyRequest().authenticated()
        )
        .csrf(csrf -> csrf.disable())           // Disable for REST APIs
        .httpBasic(Customizer.withDefaults());  // Temporary - you can remove later

    return http.build();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
