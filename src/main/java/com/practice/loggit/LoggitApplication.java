package com.practice.loggit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class LoggitApplication {

    public static void main(String[] args) {
        // 서버 위치와 무관하게 한국 시간
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Seoul"));
        SpringApplication.run(LoggitApplication.class, args);
    }

}
