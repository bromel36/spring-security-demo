package com.bromel.spring_security_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    @Bean
    public UserDetailsService userDetailService(){
        UserDetails admin = User.withUsername("admin")
                .password("123")
                .roles("ADMIN", "CUS")
                .build();


        UserDetails cus = User.withUsername("customer")
                .password("123")
                .roles("CUS")
                .build();

        return new InMemoryUserDetailsManager(admin, cus);
    }

}
