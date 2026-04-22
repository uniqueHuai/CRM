package com.ruoyi.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

/**
 * AI适配服务
 *
 * @author ruoyi
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
public class RuoYiAiApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RuoYiAiApplication.class, args);
        System.out.println("AI module started successfully.");
    }
}
