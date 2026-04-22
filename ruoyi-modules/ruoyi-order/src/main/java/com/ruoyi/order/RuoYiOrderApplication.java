package com.ruoyi.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

/**
 * 订单服务
 *
 * @author ruoyi
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
public class RuoYiOrderApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RuoYiOrderApplication.class, args);
        System.out.println("Order module started successfully.");
    }
}
