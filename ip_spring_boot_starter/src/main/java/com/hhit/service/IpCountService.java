package com.hhit.service;

import com.hhit.properties.IpProperties;
import org.springframework.scheduling.annotation.Scheduled;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class IpCountService {
    private Map<String, Integer> ipCountMap = new HashMap<>();
    @Resource
    private HttpServletRequest request;

    @Resource
    private IpProperties ipProperties;

    public void count() {
        String ip = request.getRemoteAddr();
        if (ipCountMap.containsKey(ip)) {
            int num = ipCountMap.get(ip);
            ipCountMap.put(ip, num + 1);
        } else {
            ipCountMap.put(ip, 1);
        }
    }

    @Scheduled(cron = "0/#{IpProperties.cycle} * * * * ?")
    public void print() {
        //System.out.println(ipProperties.getModel());
        //切换模式
        if (ipProperties.getModel().equals(IpProperties.LogModel.DETAIL.getValue())) {
            //细节模式
            System.out.println("        IP访问监控(detail)");
            System.out.println("+-----ip-address-----+--num--+");
            Set<Map.Entry<String, Integer>> entries = ipCountMap.entrySet();
            for (Map.Entry<String, Integer> entry : entries) {
                String ip = entry.getKey();
                Integer num = entry.getValue();
                String lineInfo = String.format("|%18s  |%6d  |", ip, num);
                System.out.println(lineInfo);
            }
            System.out.println("+--------------------+-------+");
        } else if (ipProperties.getModel().equals(IpProperties.LogModel.SIMPLE.getValue())) {
            //极简模式
            System.out.println("        IP访问监控(simple)");
            System.out.println("+-----ip-address-----+");
            Set<String> strings = ipCountMap.keySet();
            for (String key : strings) {
                String lineInfo = String.format("|%18s  |", key);
                System.out.println(lineInfo);
            }
            System.out.println("+--------------------+");
        }
        if (ipProperties.getCycleReset()) {
            ipCountMap.clear();
        }
    }
}
