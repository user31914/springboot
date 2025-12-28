package com.hhit.service.impl;

import com.hhit.service.MsgService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Service
public class MsgServiceImpl implements MsgService {


    private Map<String, String> cache = new HashMap<>();

    @Override
    public String getCode(String tele) {
        String code = tele.substring(tele.length() - 6);
        cache.put(tele, code);
        return code;
    }

    @Override
    public boolean checkCode(String tele, String code) {
        String codeStr = cache.get(tele);
        return code.equals(codeStr);
    }
}
