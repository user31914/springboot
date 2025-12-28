package com.ithh.bean;

import org.springframework.boot.autoconfigure.condition.ConditionalOnNotWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@ConditionalOnNotWebApplication
@Component("tom")
public class Cat {
}
