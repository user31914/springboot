package com.hhit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Springboot03ConfigApplication {

    public static void main(String[] args) {
        String[]arg = new String[1];
        arg[0] = "--spring.config.location=classpath:/ebank.yml";
        SpringApplication.run(Springboot03ConfigApplication.class, arg);
    }

}
