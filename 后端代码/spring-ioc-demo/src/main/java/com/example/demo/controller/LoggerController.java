package com.example.demo.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoggerController {
    private static Logger logger= LoggerFactory.getLogger(LoggerController.class);

    @RequestMapping("/logger")
    public String logger(){
        logger.info("普通日志打印");
        logger.error("错误信息");
        logger.warn("警告信息");
        logger.debug("调试信息");
        logger.trace("追踪信息");
        return "打印日志";
    }
}
