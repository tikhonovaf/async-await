package com.example.asyncdemo.config;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.r2dbc.ConnectionFactoryBuilder;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@Configuration
@EnableR2dbcRepositories
public class R2DBCConfig {

    @Bean
    ConnectionFactory connectionFactory() {
        return ConnectionFactoryBuilder.withUrl(
                "r2dbc:postgresql://localhost:5432/asyncdemo")
                .username("postgres")
                .password("password")
                .build();
    }
}
