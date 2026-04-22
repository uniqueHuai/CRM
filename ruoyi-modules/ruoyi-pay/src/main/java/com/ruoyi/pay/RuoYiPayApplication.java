package com.ruoyi.pay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

/**
 * 支付服务
 *
 * @author ruoyi
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
public class RuoYiPayApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RuoYiPayApplication.class, args);
        System.out.println("Pay module started successfully.");
    }
}
