package org.example.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/reports")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseBody
    public Map<String, Object> getReports() {
        Map<String, Object> reports = new HashMap<>();
        reports.put("totalBooks", 4);
        reports.put("totalReservations", 2);
        reports.put("activeUsers", 3);
        return reports;
    }

    @GetMapping("/users")
    @ResponseBody
    public List<Map<String, String>> getUsers() {
        return Arrays.asList(
                Map.of("username", "admin", "role", "ADMIN", "status", "active"),
                Map.of("username", "librarian", "role", "LIBRARIAN", "status", "active"),
                Map.of("username", "student", "role", "STUDENT", "status", "active"),
                Map.of("username", "guest", "role", "GUEST", "status", "active")
        );
    }
}
