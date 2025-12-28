package com.ithh;

import com.ithh.bean.CartoonCatAndMouse;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
//@Import(CartoonCatAndMouse.class)
@ConditionalOnClass(name = "org.springframework.data.redis.core.RedisOperations")
public class App {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(App.class);
        CartoonCatAndMouse cartoon = context.getBean(CartoonCatAndMouse.class);
        cartoon.play();
    }
}
