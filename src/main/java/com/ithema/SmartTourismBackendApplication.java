package com.ithema;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ithema.mapper")
public class SmartTourismBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartTourismBackendApplication.class, args);
    }

}
