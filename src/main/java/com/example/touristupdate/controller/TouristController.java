package com.example.touristupdate.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.touristupdate.entity.Tourist;
import com.example.touristupdate.repository.TouristRepository;

@RestController
@RequestMapping("/api")
public class TouristController {

    @Autowired
    private TouristRepository repository;

    private static final String VALID_TOKEN = "ABC123";
    @PostMapping("/tourists")
    public Tourist addTourist(@RequestBody Tourist tourist) {
        return repository.save(tourist);
    }

    @PutMapping("/tourists/{id}")
    public ResponseEntity<String> updateTourist(
            @PathVariable Long id,
            @RequestHeader("token") String token,
            @RequestBody Tourist data) {

        // Token validation
        if (!VALID_TOKEN.equals(token)) {
            return ResponseEntity
                    .status(500)
                    .body("Invalid token");
        }

        // Fetch existing tourist
        Optional<Tourist> optionalTourist =
                repository.findById(id);

        if (optionalTourist.isEmpty()) {
            return ResponseEntity
                    .notFound()
                    .build();
        }

        // Update existing record
        Tourist tourist = optionalTourist.get();

        tourist.setName(data.getName());
        tourist.setVisitedDestination(
                data.getVisitedDestination());
        tourist.setContact(data.getContact());

        // Save changes
        repository.save(tourist);

        return ResponseEntity
                .ok("Tourist updated successfully");
    }
}