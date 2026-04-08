package com.example.feedback.controller;

import com.example.feedback.model.Feedback;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @PostMapping
    public String submitFeedback(@Valid @RequestBody Feedback feedback) {
        return "Feedback submitted successfully!";
    }
}