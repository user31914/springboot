package com.hhit.config;

import net.rubyeye.xmemcached.MemcachedClient;
import net.rubyeye.xmemcached.MemcachedClientBuilder;
import net.rubyeye.xmemcached.XMemcachedClient;
import net.rubyeye.xmemcached.XMemcachedClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import java.io.IOException;

@Configuration
public class XMemcachedConfig {
    @Resource
    private XMemcachedProperties properties;
    @Bean
    public MemcachedClient getXMemcachedClient() throws IOException {
        MemcachedClientBuilder builder = new XMemcachedClientBuilder(properties.getServers());
        return builder.build();
    }
}
