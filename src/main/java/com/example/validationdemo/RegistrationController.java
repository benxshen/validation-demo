package com.example.validationdemo;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RegistrationController {

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        // If validation passes, simply echo back a success message
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new SimpleMessage("ok", "User registered: " + req.getEmail()));
    }

    public record SimpleMessage(String status, String message) {}
}
