package com.hhit;

import com.hhit.service.BookService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Arrays;

@SpringBootApplication
public class Springboot06SqlApplication {

    public static void main(String[] args) {


        ConfigurableApplicationContext ctx = SpringApplication.run(Springboot06SqlApplication.class, args);
        String[] beanNamesForType = ctx.getBeanNamesForType(BookService.class);
        System.out.println(Arrays.toString(beanNamesForType));

    }

}
