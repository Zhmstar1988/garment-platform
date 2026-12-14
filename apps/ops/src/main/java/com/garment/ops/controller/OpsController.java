package com.garment.ops.controller;

import com.garment.common.core.result.R;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ops")
@Tag(name = "运维与配置")
public class OpsController {

    @Value("${spring.application.name:ops-service}")
    private String appName;

    @GetMapping("/health")
    public R<Map<String, Object>> health() {
        Map<String, Object> info = new HashMap<>();
        info.put("status", "UP");
        info.put("app", appName);
        info.put("timestamp", System.currentTimeMillis());
        return R.ok(info);
    }

    @GetMapping("/info")
    public R<Map<String, Object>> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("app", appName);
        info.put("version", "1.0.0-SNAPSHOT");
        info.put("description", "Garment Production Management Platform Ops Service");
        return R.ok(info);
    }

    @PostMapping("/reload")
    public R<Void> reloadConfig() {
        return R.ok();
    }
}
