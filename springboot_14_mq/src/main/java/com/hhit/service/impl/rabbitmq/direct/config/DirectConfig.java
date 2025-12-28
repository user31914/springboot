package com.hhit.service.impl.rabbitmq.direct.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
public class DirectConfig {
    @Bean
    public Queue directQueue(){
        return  new Queue("direct_queue");
    }

    @Bean
    public Exchange directExchange(){
        return new DirectExchange("direct_exchange");
    }

    @Bean
    public Binding bindingDirect(){
        return BindingBuilder.bind(directQueue()).to(directExchange()).with("direct_binding").noargs();

    }
}
