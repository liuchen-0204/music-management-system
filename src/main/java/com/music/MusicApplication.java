package com.music;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MusicApplication {
    public static void main(String[] args) {
        SpringApplication.run(MusicApplication.class, args);
        System.out.println("========================================");
        System.out.println("音乐管理系统已启动!");
        System.out.println("访问地址: http://localhost:8080/music/");
        System.out.println("========================================");
    }
}