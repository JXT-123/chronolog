package com.jxt.chronolog.web;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.jxt.chronolog")
@MapperScan("com.jxt.chronolog.domain.mapper")
public class ChronologWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChronologWebApplication.class, args);
    }

}
