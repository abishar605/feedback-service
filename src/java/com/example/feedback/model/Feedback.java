package com.example.feedback.model;

import jakarta.validation.constraints.*;

public class Feedback {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Message cannot be empty")
    private String message;

    @Min(1)
    @Max(5)
    private int rating;

    // Getters & Setters
}