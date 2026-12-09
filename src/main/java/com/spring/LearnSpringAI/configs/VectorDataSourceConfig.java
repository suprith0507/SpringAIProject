package com.spring.LearnSpringAI.configs;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class VectorDataSourceConfig {

    @Bean(name = "vectorDataSource")
    @ConfigurationProperties(prefix = "vector.datasource")
    public DataSource vectorDataSource() {

        return DataSourceBuilder
                .create()
                .type(HikariDataSource.class)
                .build();
    }
}

//without this we will not be able to configure second datasource.
//spring by default configures spring.datasource
//if you want another datasource to be created then you need to tell it to create a bean of it using config