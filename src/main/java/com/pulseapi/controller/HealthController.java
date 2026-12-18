
package com.pulseapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> healthCheck() {
        return Map.of(
            "message", "PulseAPI is running!",
            "status", "UP"
        );
    }

    @GetMapping("/info")
    public Map<String, String> getinfo() {
        return Map.of(
            "application","pulseAPI",
            "version","1.0.0",
            "description","API Monitoring and Analytics Platform"
        );
    }

    @GetMapping("/status")
    public Map<String, String> getstatus() {
        return Map.of(
            "status","ACTIVE","environment","development"
        );
    }
}