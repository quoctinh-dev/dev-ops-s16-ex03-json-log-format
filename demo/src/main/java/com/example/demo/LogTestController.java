package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogTestController {

    private static final Logger log = LoggerFactory.getLogger(LogTestController.class);

    @GetMapping("/test-error")
    public String triggerError() {
        try {
            int result = 10 / 0;
            return String.valueOf(result);
        } catch (ArithmeticException ex) {
            log.error("Đã xảy ra lỗi chia cho 0 khi xử lý request", ex);
            return "Logged error as JSON";
        }
    }
}}
