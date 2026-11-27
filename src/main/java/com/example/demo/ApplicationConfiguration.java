package com.example.demo;

import com.example.demo.persistence.ItemPersistence;
import com.example.demo.repository.ItemRepository;
import com.example.demo.service.ItemService;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class ApplicationConfiguration {


    @Bean
    public DataSource getDataSource() {
        return DataSourceBuilder.create()
                .url("jdbc:postgresql://localhost:5432/demo")
                .username("demo")
                .password("demo")
                .build();
    }

    @Bean
    public ItemService toDoService(ItemPersistence itemPersistence) {
        return new ItemService(itemPersistence);
    }
}
