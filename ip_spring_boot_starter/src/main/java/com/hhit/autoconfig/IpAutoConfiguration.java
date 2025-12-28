package com.hhit.autoconfig;

import com.hhit.properties.IpProperties;
import com.hhit.service.IpCountService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;

@Import({IpCountService.class, IpProperties.class})
@EnableScheduling
//@EnableConfigurationProperties(IpProperties.class)
public class IpAutoConfiguration {

}
