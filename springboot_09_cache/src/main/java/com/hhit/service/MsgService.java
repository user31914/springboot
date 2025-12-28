package com.hhit.service;

public interface MsgService {
    String getCode(String tele);

    boolean checkCode(String tele, String code);
}
