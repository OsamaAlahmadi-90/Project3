package com.example.project3.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@org.springframework.context.annotation.Configuration
@EnableWebSecurity
public class Configuration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm ->
                        sm.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/api/v1/auth/register/customer", "/api/v1/auth/register/employee").permitAll()

                        .requestMatchers("/api/v1/user/get", "/api/v1/user/get/{userId}", "/api/v1/user/update/{userId}", "/api/v1/user/delete/{userId}").hasAuthority("ADMIN")
                        .requestMatchers("/api/v1/employee/get", "/api/v1/employee/get/{employeeId}", "/api/v1/employee/update/{employeeId}", "/api/v1/employee/delete/{employeeId}").hasAuthority("ADMIN")
                        .requestMatchers("/api/v1/customer/get", "/api/v1/customer/get/{customerId}", "/api/v1/customer/update/{customerId}", "/api/v1/customer/delete/{customerId}").hasAuthority("ADMIN")
                        .requestMatchers("/api/v1/account/get", "/api/v1/account/get/{accountId}", "/api/v1/account/update/{accountId}", "/api/v1/account/delete/{accountId}", "/api/v1/account/activate/{accountId}", "/api/v1/account/block/{accountId}").hasAuthority("ADMIN")

                        .requestMatchers("/api/v1/account/create", "/api/v1/account/my-accounts", "/api/v1/account/deposit", "/api/v1/account/withdraw", "/api/v1/account/transfer").hasAuthority("CUSTOMER")

                        .anyRequest().authenticated()
                )
                .logout(logout -> logout
                        .logoutUrl("/api/v1/auth/logout")
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                )
                .httpBasic(basic -> {})
                .build();
    }

}