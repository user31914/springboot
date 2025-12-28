package com.ithh.config;

import com.ithh.bean.MyImportSelector;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

//@Import(MyImportSelector.class)
@ComponentScan(value = "com.ithh.bean")
public class SpringConfig {
}
