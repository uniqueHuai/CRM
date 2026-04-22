package com.ruoyi.cs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

/**
 * 客服服务
 *
 * @author ruoyi
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
public class RuoYiCsApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RuoYiCsApplication.class, args);
        System.out.println("CS module started successfully.");
    }
}
