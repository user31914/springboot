package com.ithh.bean;

import org.springframework.context.annotation.ImportSelector;
import org.springframework.core.type.AnnotationMetadata;

public class MyImportSelector implements ImportSelector {
    @Override
    public String[] selectImports(AnnotationMetadata metadata) {
       boolean flag =metadata.hasAnnotation("org.springframework.context.annotation.Configuration");

        return flag ? new String[]{"com.ithh.bean.Cat"} : new String[]{"com.ithh.bean.Dog"};
    }
}
