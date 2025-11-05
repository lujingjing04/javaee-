package com.example.demo;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {
    private List<MessageInfo> messageInfos=new ArrayList<>();

    @RequestMapping("/getList")
    public List<MessageInfo> getList(){
        return messageInfos;
    }
    @RequestMapping("publish")
    public boolean publish(MessageInfo messageInfo){
        System.out.println(messageInfo);
        if(StringUtils.hasLength((messageInfo.getMessage()))
        &&StringUtils.hasLength(messageInfo.getFrom())
        &&StringUtils.hasLength(messageInfo.getTo())){
            return true;
        }
        return false;
    }
}
