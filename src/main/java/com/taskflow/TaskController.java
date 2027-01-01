package com.taskflow;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    @GetMapping("/")
    public String home() {
        return "Welcome to TaskFlow!";
    }

    @GetMapping("/tasks")
    public String tasks() {
    return "1. Learn Git, 2. Learn Docker, 3. Learn Kubernetes, 4. Learn CI/CD,5. learn python , 6. Java";
    }
}