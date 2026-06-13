package com.ironhacklab13.ElearningPlatformApplication.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/debug")
public class DebugController {

    @Value("${jwt.secret}")
    private String jwtSecret;

    // PUBLIC — no token needed. Verifies jwt.secret is loaded correctly.
    @GetMapping("/secret")
    public Map<String, String> showSecret() {
        return Map.of(
            "secretLength",     String.valueOf(jwtSecret.length()),
            "secretFirst10",    jwtSecret.substring(0, Math.min(10, jwtSecret.length())),
            "secretLast5",      jwtSecret.substring(Math.max(0, jwtSecret.length() - 5))
        );
    }
}
