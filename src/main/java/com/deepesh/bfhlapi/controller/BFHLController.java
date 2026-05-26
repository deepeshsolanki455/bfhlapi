package com.deepesh.bfhlapi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class BFHLController {

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "running");
        return response;
    }

    @PostMapping("/bfhl")
    public Map<String, Object> bfhl(@RequestBody Map<String, List<String>> request) {

        List<String> data = request.get("data");

        List<String> numbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();

        int sum = 0;

        for (String item : data) {

            if (item.matches("\\d+")) {
                numbers.add(item);
                sum += Integer.parseInt(item);
            } else {
                alphabets.add(item);
            }
        }

        Map<String, Object> response = new HashMap<>();

        response.put("is_success", true);
        response.put("user_id", "deepesh_231415");
        response.put("email", "deepeshsolanki231415@acropolis.in");
        response.put("roll_number", "231415");
        response.put("numbers", numbers);
        response.put("alphabets", alphabets);
        response.put("sum", String.valueOf(sum));

        return response;
    }
}