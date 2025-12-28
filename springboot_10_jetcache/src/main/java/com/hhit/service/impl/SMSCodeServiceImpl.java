package com.hhit.service.impl;

import com.alicp.jetcache.Cache;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.anno.CreateCache;
import com.hhit.domain.SMS;
import com.hhit.service.SMSCodeService;
import com.hhit.utils.CodeUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
public class SMSCodeServiceImpl implements SMSCodeService {
    @Resource
    private CodeUtils utils;

    @CreateCache(area = "sms", name = "jetCache", expire = 3600, timeUnit = TimeUnit.SECONDS,cacheType = CacheType.LOCAL)
    private Cache<String, String> jetCache;

    @Override
    public String getCode(String tele) {
        String code = this.utils.getCode(tele);
        jetCache.put(tele, code);
        return code;
    }

    @Override
    public boolean checkCode(SMS smsCode) {
        String code = jetCache.get(smsCode.getTele());
        return smsCode.getCode().equals(code);
    }

}
