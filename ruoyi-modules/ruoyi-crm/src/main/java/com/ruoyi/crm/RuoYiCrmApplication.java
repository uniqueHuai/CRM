package com.ruoyi.crm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

/**
 * CRM服务
 *
 * @author ruoyi
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
public class RuoYiCrmApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RuoYiCrmApplication.class, args);
        System.out.println("CRM module started successfully.");
    }
}
