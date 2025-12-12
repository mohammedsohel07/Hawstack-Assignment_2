package com.example.ratingapi.service;

import com.example.ratingapi.model.CourseRating;
import com.example.ratingapi.repository.CourseRatingRepository;
import com.example.ratingapi.repository.EnrollmentRepository;
import com.example.ratingapi.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RatingService {

    private final CourseRatingRepository ratingRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;

    public RatingService(CourseRatingRepository ratingRepository, EnrollmentRepository enrollmentRepository, UserRepository userRepository) {
        this.ratingRepository = ratingRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
    }

    public boolean isUserEnrolled(Long userId, Long courseId) {
        return enrollmentRepository.findByUserIdAndCourseId(userId, courseId).isPresent();
    }

    public CourseRating addOrUpdateRating(Long userId, Long courseId, Integer rating) {
        Optional<CourseRating> existing = ratingRepository.findByUserIdAndCourseId(userId, courseId);
        CourseRating cr;
        if (existing.isPresent()) {
            cr = existing.get();
            cr.setRating(rating);
        } else {
            cr = new CourseRating(System.currentTimeMillis(), userId, courseId, rating);
        }
        return ratingRepository.save(cr);
    }

    public double getAverageRating(Long courseId) {
        List<CourseRating> list = ratingRepository.findByCourseId(courseId);
        if (list.isEmpty()) return 0.0;
        return list.stream().mapToInt(CourseRating::getRating).average().orElse(0.0);
    }

    public long getTotalRatings(Long courseId) {
        return ratingRepository.findByCourseId(courseId).size();
    }
}
