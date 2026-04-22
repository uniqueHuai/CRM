package com.ruoyi.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 新业务服务路由基线。
 *
 * @author ruoyi
 */
@Configuration
public class BusinessRouteConfig
{
    @Bean
    public RouteLocator businessRouteLocator(RouteLocatorBuilder builder)
    {
        return builder.routes()
                .route("ruoyi-crm-business", r -> r.path("/admin/crm/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-crm"))
                .route("ruoyi-member-admin", r -> r.path("/admin/member/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-member"))
                .route("ruoyi-member-api", r -> r.path("/api/member/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-member"))
                .route("ruoyi-mall-admin", r -> r.path("/admin/mall/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-mall"))
                .route("ruoyi-mall-api", r -> r.path("/api/mall/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-mall"))
                .route("ruoyi-order-admin", r -> r.path("/admin/order/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-order"))
                .route("ruoyi-order-api", r -> r.path("/api/order/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-order"))
                .route("ruoyi-pay-admin", r -> r.path("/admin/pay/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-pay"))
                .route("ruoyi-pay-api", r -> r.path("/api/pay/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-pay"))
                .route("ruoyi-cs-admin", r -> r.path("/admin/cs/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-cs"))
                .route("ruoyi-cs-api", r -> r.path("/api/cs/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-cs"))
                .route("ruoyi-ai-admin", r -> r.path("/admin/ai/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-ai"))
                .route("ruoyi-ai-tools", r -> r.path("/ai/tools/**")
                        .filters(f -> f.stripPrefix(2))
                        .uri("lb://ruoyi-ai"))
                .build();
    }
}
