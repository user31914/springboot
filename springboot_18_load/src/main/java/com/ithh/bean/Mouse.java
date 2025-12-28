package com.ithh.bean;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@ConditionalOnBean(name="tom")
@Component("jerry")
public class Mouse {
}
