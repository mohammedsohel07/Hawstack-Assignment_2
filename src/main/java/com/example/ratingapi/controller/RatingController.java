package com.example.ratingapi.controller;

import com.example.ratingapi.model.CourseRating;
import com.example.ratingapi.service.RatingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/courses/{courseId}")
public class RatingController {

    private final RatingService service;

    public RatingController(RatingService service) {
        this.service = service;
    }

    @PostMapping("/rating")
    public ResponseEntity<?> addRating(@PathVariable Long courseId, @RequestBody Map<String, Object> body) {
        Long userId = ((Number) body.get("userId")).longValue();
        Integer rating = ((Number) body.get("rating")).intValue();
        if (!service.isUserEnrolled(userId, courseId)) {
            return ResponseEntity.status(403).body("User not enrolled in course");
        }
        CourseRating cr = service.addOrUpdateRating(userId, courseId, rating);
        return ResponseEntity.ok(cr);
    }

    @GetMapping("/rating")
    public ResponseEntity<?> getRating(@PathVariable Long courseId) {
        double avg = service.getAverageRating(courseId);
        long total = service.getTotalRatings(courseId);
        return ResponseEntity.ok(Map.of("courseId", courseId, "averageRating", avg, "totalRatings", total));
    }
}
