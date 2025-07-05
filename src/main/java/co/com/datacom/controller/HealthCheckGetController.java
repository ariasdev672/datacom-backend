package co.com.datacom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthCheckGetController {

    @GetMapping("/health-check")
    public Map<String, String> index() {
        Map<String, String> response = Map.of("status", "UP");
        return response;
    }
}


