package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class DatabaseConfig {

//    @Bean
//    public ConnectionFactoryInitializer initializer(ConnectionFactory connectionFactory) {
//        ConnectionFactoryInitializer initializer = new ConnectionFactoryInitializer();
//        initializer.setConnectionFactory(connectionFactory);
//
//        // Cargar schema.sql automáticamente al iniciar
//        initializer.setDatabasePopulator(
//                new ResourceDatabasePopulator(new ClassPathResource("schema.sql"))
//        );
//        return initializer;
//    }
}
