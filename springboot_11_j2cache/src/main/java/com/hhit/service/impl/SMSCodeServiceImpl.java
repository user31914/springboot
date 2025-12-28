package com.hhit.service.impl;
import com.hhit.domain.SMS;
import com.hhit.service.SMSCodeService;
import com.hhit.utils.CodeUtils;
import net.oschina.j2cache.CacheChannel;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Service
public class SMSCodeServiceImpl implements SMSCodeService {
    @Resource
    private CodeUtils utils;
    @Resource
    private CacheChannel cacheChannel;

    @Override
    public String getCode(String tele) {
        String code = this.utils.getCode(tele);
        cacheChannel.set("sms",tele,code);
        return code;
    }

    @Override
    public boolean checkCode(SMS smsCode) {
        String code = cacheChannel.get("sms", smsCode.getTele()).asString();
        return smsCode.getCode().equals(code);
    }

}
