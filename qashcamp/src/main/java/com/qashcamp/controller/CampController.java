package com.qashcamp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qashcamp.model.Camp;
import com.qashcamp.repository.CampRepository;

@RestController
@RequestMapping("/api/camps")
public class CampController {

    private final CampRepository campRepository;

    public CampController(CampRepository campRepository) {
        this.campRepository = campRepository;
    }

    // 👋 Greeting endpoint (put this first)
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from QashCamp API 👋";
    }

    // Get all camps
    @GetMapping
    public List<Camp> getAllCamps() {
        return campRepository.findAll();
    }

    // Create a new camp
    @PostMapping
    public Camp createCamp(@RequestBody Camp camp) {
        return campRepository.save(camp);
    }

    // Get camp by ID
    @GetMapping("/{id}")
    public Camp getCampById(@PathVariable Long id) {
        return campRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Camp not found"));
    }
}
