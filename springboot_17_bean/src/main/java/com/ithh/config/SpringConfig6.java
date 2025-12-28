package com.ithh.config;

import com.ithh.bean.MyImportSelector;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
//@Configuration
@Import(MyImportSelector.class)
public class SpringConfig6 {
}
