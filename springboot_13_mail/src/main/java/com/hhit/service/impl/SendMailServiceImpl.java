package com.hhit.service.impl;

import com.hhit.service.SendMailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.File;

@Service
public class SendMailServiceImpl implements SendMailService {
    //发送人
    private String to = "1684603473@qq.com";
    //接收人
    //private String to = "1355785638@qq.com";
    private String from = "ithh888888@126.com";
    //标题
    private String title = "CSDN博客文章";
    //正文内容
    private String context = "<img src='https://tse3.mm.bing.net/th/id/OIP.gT4_vtwNOsCwzqDrbvtUpQHaLy?rs=1&pid=ImgDetMain&o=7&rm=3'/>";

    @Resource
    private JavaMailSender sender;

    @Override
    public void sendMsg() {
        //发送普通的邮件
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setFrom(from+"(黄华)");
//        message.setTo(to);
//        message.setSubject(title);
//        message.setText(context);

        //发送html格式的邮件以及附件
        MimeMessage message = sender.createMimeMessage();

        File file = new File("D:\\project\\springboot\\springboot_13_mail\\hh.jpg");
        try {
            MimeMessageHelper helper = new MimeMessageHelper(message,true);
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject(title);
            helper.setText(context,true);
            helper.addAttachment(file.getName()+".jpg",file);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

        sender.send(message);


    }
}
