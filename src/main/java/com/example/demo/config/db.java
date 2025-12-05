package com.example.demo.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class db {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/db-test")
    public String testConnection() {
        try {
            jdbcTemplate.execute("SELECT 1");
            return " Database connected successfully!";
        } catch (Exception e) {
            return " Database connection failed: " + e.getMessage();
        }
    }
}
