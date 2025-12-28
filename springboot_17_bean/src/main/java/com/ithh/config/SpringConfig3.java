package com.ithh.config;

import com.ithh.bean.DogFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan({"com.ithh.bean", "com.ithh.config"})
public class SpringConfig3 {
    @Bean
    public DogFactoryBean dog() {
        return new DogFactoryBean();
    }
}
