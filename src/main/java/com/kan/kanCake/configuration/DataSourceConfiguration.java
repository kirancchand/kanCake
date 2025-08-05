package com.kan.kanCake.configuration;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

@Configuration
public class DataSourceConfiguration {
    
    @Bean
    @Qualifier("springDataSource")
    @Primary
    @ConfigurationProperties(prefix="spring.datasource")
    DataSource springDataSource() {
        return DataSourceBuilder.create().build();
    }
    
    @Bean
    @Qualifier("kanJdbcTemplate")
    JdbcTemplate kanJdbcTemplate(@Qualifier("springDataSource")DataSource springDataSource) {
        return new JdbcTemplate(springDataSource);
    }
    
    @Bean
    @Qualifier("kanNamedJdbcTemplate")
    NamedParameterJdbcTemplate kanNamedJdbcTemplate(@Qualifier("springDataSource")DataSource kanNamedJdbcTemplate) {
        return new NamedParameterJdbcTemplate(kanNamedJdbcTemplate);
    }

}
