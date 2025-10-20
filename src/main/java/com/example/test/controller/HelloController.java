package com.example.test.controller;

import com.example.test.Entity.HelloEntity;
import com.example.test.repository.HelloRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HelloController {

    private final HelloRepository helloRepository;
    public  HelloController(HelloRepository helloRepository) {
        this.helloRepository = helloRepository;
    }

    @GetMapping("/")
    public String  hello() {
        return "Hello World";
    }

    @GetMapping("/name")
    public String getName() {
        List<HelloEntity> helloEntities = helloRepository.findAll();
        HelloEntity helloEntity = helloEntities.get(0);
        return helloEntity.getName();
    }
}
