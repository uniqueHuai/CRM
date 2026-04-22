package com.ruoyi.mall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;

/**
 * 商城商品服务
 *
 * @author ruoyi
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
public class RuoYiMallApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(RuoYiMallApplication.class, args);
        System.out.println("Mall module started successfully.");
    }
}
