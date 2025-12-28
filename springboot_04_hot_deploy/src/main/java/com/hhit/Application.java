package com.hhit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
//       String[]arg = new String[1];
//       arg[0] = "--server.port=8081";
//        SpringApplication.run(Application.class, arg);

        //可以在启动boot程序时断开读取外部临时配置对应的入口，也就是去掉调取外部的形参
        String[] arg = {"--server.port=80"};
        SpringApplication.run(Application.class,arg);
    }

}
