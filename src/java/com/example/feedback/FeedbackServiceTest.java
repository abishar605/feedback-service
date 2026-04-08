package com.example.feedback;

import com.example.feedback.model.Feedback;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FeedbackServiceTest {

    @Test
    void testValidFeedback() {
        Feedback feedback = new Feedback();
        feedback.setName("Nisha");
        feedback.setEmail("nisha@gmail.com");
        feedback.setMessage("Good service");
        feedback.setRating(5);

        assertEquals("Nisha", feedback.getName());
    }

    @Test
    void testInvalidEmail() {
        Feedback feedback = new Feedback();
        feedback.setEmail("wrong-email");

        assertFalse(feedback.getEmail().contains("@"));
    }
}