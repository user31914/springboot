package com.ithh.config;

import com.ithh.bean.Dog;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration()
public class SpringConfig33 {
    @Bean
    public Dog getDog(){
        return new Dog();
    }
}
