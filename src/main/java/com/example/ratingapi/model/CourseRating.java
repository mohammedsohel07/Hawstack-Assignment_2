package com.example.ratingapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "course_ratings", uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id","course_id"})})
public class CourseRating {
    @Id private Long id;
    private Long userId;
    private Long courseId;
    private Integer rating;
    public CourseRating() {}
    public CourseRating(Long id, Long userId, Long courseId, Integer rating){this.id=id;this.userId=userId;this.courseId=courseId;this.rating=rating;}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;} public void setUserId(Long userId){this.userId=userId;}
    public Long getCourseId(){return courseId;} public void setCourseId(Long courseId){this.courseId=courseId;}
    public Integer getRating(){return rating;} public void setRating(Integer rating){this.rating=rating;}
}
