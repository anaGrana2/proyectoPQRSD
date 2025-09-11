package com.usta.proyectopqrsd.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Security configuration class for the application.
 * 
 * This class is responsible for defining beans related to security,
 * in particular the password encoder used for encoding and verifying
 * user passwords. It ensures that sensitive data such as user credentials
 * are securely stored using a hashing algorithm.
 */
@Configuration
public class SecurityConfig {

    /**
     * Defines a PasswordEncoder bean for the Spring context.
     *
     * @return a BCryptPasswordEncoder instance.
     * 
     * Notes:
     * - BCrypt is a strong hashing algorithm specifically designed for password storage.
     * - The returned PasswordEncoder will be automatically injected into 
     *   other components (e.g., authentication services) that require it.
     * - By default, BCrypt generates a random salt internally for each password.
     * 
     * Limitations:
     * - The strength (work factor) is not explicitly defined here,
     *   so it will use the default value provided by Spring Security.
     *   If higher security is required, consider specifying a custom strength parameter.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

/**
 * Summary:
 * This file defines the SecurityConfig class, a Spring configuration class
 * that provides a PasswordEncoder bean using BCrypt. It ensures that
 * user passwords are hashed before being stored or validated,
 * improving security across authentication processes.
 */
