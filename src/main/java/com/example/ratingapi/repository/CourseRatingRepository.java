package com.example.ratingapi.repository;

import com.example.ratingapi.model.CourseRating;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface CourseRatingRepository extends JpaRepository<CourseRating, Long> {
    Optional<CourseRating> findByUserIdAndCourseId(Long userId, Long courseId);
    List<CourseRating> findByCourseId(Long courseId);
}
