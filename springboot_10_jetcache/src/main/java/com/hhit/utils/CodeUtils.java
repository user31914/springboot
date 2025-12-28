package com.hhit.utils;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
public class CodeUtils {
    private String[] strs = {"000000", "00000", "0000", "000", "00", "0", ""};

    public String getCode(String tele) {
        int hash = tele.hashCode();
        int password = 20251224;
        long res = hash ^ password;
        long time = System.currentTimeMillis();
        res = res ^ time;
        long code = res % 1000000;
        code = code < 0 ? -code : code;
        String codeStr = code + "";
        int len = codeStr.length();
        codeStr = strs[len] + codeStr;
        return codeStr;
    }
    @Cacheable(value = "codeSpace",key = "#tele")
    public String getCacheCode(String tele){
        return null;
    }
}
