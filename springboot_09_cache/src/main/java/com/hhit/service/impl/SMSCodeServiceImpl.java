package com.hhit.service.impl;

import com.hhit.domain.SMS;
import com.hhit.service.SMSCodeService;
import com.hhit.utils.CodeUtils;
import net.rubyeye.xmemcached.MemcachedClient;
import net.rubyeye.xmemcached.exception.MemcachedException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeoutException;

@Service
public class SMSCodeServiceImpl implements SMSCodeService {
    @Resource
    private CodeUtils utils;

    @Resource
    private MemcachedClient client;

    @Override
    public String getCode(String tele) {
        String code = this.utils.getCode(tele);
        try {
            client.set(tele, 0, code);
        } catch (TimeoutException | InterruptedException | MemcachedException e) {
            throw new RuntimeException(e);
        }
        return code;
    }

    @Override
    public boolean checkCode(SMS smsCode) {
        String cacheCode = null;
        try {
            cacheCode = client.get(smsCode.getTele()).toString();
        } catch (TimeoutException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (MemcachedException e) {
            throw new RuntimeException(e);
        }

        return smsCode.getCode().equals(cacheCode);
    }


    // 以下使用其他缓存
//    @Override
//    //@Cacheable(value = "codeSpace",key = "#tele")
//    @CachePut(value = "codeSpace", key = "#tele")
//    public String getCode(String tele) {
//        return utils.getCode(tele);
//    }
//
//    @Override
//    public boolean checkCode(SMS smsCode) {
//        String code = smsCode.getCode();
//        String cacheCode = utils.getCacheCode(smsCode.getTele());
//        return code.equals(cacheCode);
//    }
}
