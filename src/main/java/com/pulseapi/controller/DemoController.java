package com.pulseapi.controller;

import com.pulseapi.dto.DemoRequest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController 
@RequestMapping("/api/demo")

public class DemoController {
    @PostMapping
    public ResponseEntity<Map<String, String>> createDemo(@Valid @RequestBody DemoRequest request) {
        
        Map<String, String> response = Map.of(
            "message","Demo Created successfully",
            "name",request.getName()
        );
        
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
       
    }
}
