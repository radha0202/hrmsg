package com.example.hr_msg.controller;

import com.example.hr_msg.model.Candidate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/candidate")
public class CandidateController {

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping
    public ResponseEntity<String> sendCandidateMessage(@RequestBody Candidate candidate) {
        // URL of notification-service
        String notificationServiceUrl = "http://localhost:8081/api/notify";

        // Send request to notification service
        ResponseEntity<String> response = restTemplate.postForEntity(
                notificationServiceUrl,
                candidate,
                String.class
        );

        return ResponseEntity.ok("HR_MSG Service: " + response.getBody());
    }
}
