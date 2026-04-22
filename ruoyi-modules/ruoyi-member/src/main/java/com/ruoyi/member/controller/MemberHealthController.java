package com.ruoyi.member.controller;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.web.controller.BaseController;
import com.ruoyi.common.core.web.domain.AjaxResult;
import com.ruoyi.common.security.annotation.RequiresPermissions;

/**
 * 会员服务基础接口
 *
 * @author ruoyi
 */
@RestController
public class MemberHealthController extends BaseController
{
    @GetMapping("/health")
    public AjaxResult health()
    {
        return success(buildStatus("ruoyi-member", "会员服务"));
    }

    @RequiresPermissions("member:baseline:view")
    @GetMapping("/baseline")
    public AjaxResult baseline()
    {
        return success(buildStatus("ruoyi-member", "会员服务权限校验接口"));
    }

    private Map<String, Object> buildStatus(String service, String description)
    {
        Map<String, Object> status = new LinkedHashMap<>();
        status.put("service", service);
        status.put("description", description);
        status.put("status", "UP");
        return status;
    }
}
