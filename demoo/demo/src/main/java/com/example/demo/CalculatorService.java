package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    private Integer memory = null;

    public int add(int a, int b) {
        int result = a + b;
        memory = result;
        return result;
    }

    public int sub(int a, int b) {
        int result = a - b;
        memory = result;
        return result;
    }

    public Integer getMemory() {
        return memory;
    }

    public void clearMemory() {
        memory = null;
    }
}