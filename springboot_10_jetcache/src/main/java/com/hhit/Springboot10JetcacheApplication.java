package com.hhit;

import com.alicp.jetcache.anno.config.EnableCreateCacheAnnotation;
import com.alicp.jetcache.anno.config.EnableMethodCache;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableCreateCacheAnnotation
@EnableMethodCache(basePackages = "com.hhit")
public class Springboot10JetcacheApplication {

    public static void main(String[] args) {
        SpringApplication.run(Springboot10JetcacheApplication.class, args);
    }

}
