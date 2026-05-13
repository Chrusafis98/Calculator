package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/calc")
public class CalculatorController {
    private final CalculatorService calculatorService;

    @Autowired
    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public ResponseEntity<Map<String, Object>> add(@RequestParam int a, @RequestParam int b) {
        int result = calculatorService.add(a, b);
        Map<String, Object> response = new HashMap<>();
        response.put("result", result);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/sub")
    public ResponseEntity<Map<String, Object>> sub(@RequestParam int a, @RequestParam int b) {
        int result = calculatorService.sub(a, b);
        Map<String, Object> response = new HashMap<>();
        response.put("result", result);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/memory")
    public ResponseEntity<Map<String, Object>> getMemory() {
        Map<String, Object> response = new HashMap<>();
        Integer memory = calculatorService.getMemory();
        response.put("memory", memory);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/memory/clear")
    public ResponseEntity<Map<String, Object>> clearMemory() {
        calculatorService.clearMemory();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Memory cleared");
        return ResponseEntity.ok(response);
    }
}