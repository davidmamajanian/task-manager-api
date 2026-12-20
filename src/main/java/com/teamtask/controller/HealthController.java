package com.teamtask.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    private final JdbcTemplate jdbcTemplate;

    public HealthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "OK",
                "service", "Task Manager API (Spring Boot + Tomcat)"
        );
    }

    @GetMapping("/health/db")
    public Map<String, Object> healthDb() {
        Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        String dbName = jdbcTemplate.queryForObject("SELECT current_database()", String.class);
        return Map.of(
                "status", result != null && result == 1 ? "OK" : "ERROR",
                "database", "PostgreSQL connected via JDBC",
                "dbName", dbName != null ? dbName : "unknown"
        );
    }
}
