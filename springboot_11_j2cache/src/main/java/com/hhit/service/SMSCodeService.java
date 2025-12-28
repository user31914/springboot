package com.hhit.service;

import com.hhit.domain.SMS;

public interface SMSCodeService {
    String getCode(String tele);

    boolean checkCode(SMS smsCode);
}
