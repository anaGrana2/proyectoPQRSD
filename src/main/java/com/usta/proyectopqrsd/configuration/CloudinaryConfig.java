package com.usta.proyectopqrsd.configuration;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

/**
 * Configuration class for integrating Cloudinary with the Spring Boot application.
 * 
 * This class sets up a Cloudinary bean using values injected from the application's
 * configuration file (application.properties or application.yml).
 * It allows other components of the application to interact with Cloudinary services
 * such as uploading, managing, and retrieving media files.
 */
@Configuration
public class CloudinaryConfig {

    /**
     * Cloudinary account's cloud name.
     * Value is injected from the application's configuration using the key 'cloudinary.cloud_name'.
     */
    @Value("${cloudinary.cloud_name}")
    private String cloudName;

    /**
     * Cloudinary account's API key.
     * Value is injected from the application's configuration using the key 'cloudinary.api_key'.
     */
    @Value("${cloudinary.api_key}")
    private String apiKey;

    /**
     * Cloudinary account's API secret.
     * Value is injected from the application's configuration using the key 'cloudinary.api_secret'.
     */
    @Value("${cloudinary.api_secret}")
    private String apiSecret;

    /**
     * Creates and configures a Cloudinary bean.
     *
     * @return a Cloudinary instance configured with credentials and secure connection.
     * 
     * Notes:
     * - The credentials are taken from application properties.
     * - "secure" is set to true to enforce HTTPS connections.
     * - This bean will be managed by the Spring context and can be injected into services
     *   that need to interact with Cloudinary.
     */
    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(Map.of(
            "cloud_name", cloudName,
            "api_key", apiKey,
            "api_secret", apiSecret,
            "secure", true
        ));
    }
}

/**
 * Summary:
 * This file defines the CloudinaryConfig class, a Spring configuration class responsible
 * for providing a pre-configured Cloudinary bean. It loads the cloud name, API key, and API secret
 * from the application properties, ensures secure connections, and makes the Cloudinary client
 * available for injection throughout the application.
 */
