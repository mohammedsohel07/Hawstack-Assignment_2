package com.example.ratingapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "enrollments")
public class Enrollment {
    @Id private Long id;
    private Long userId;
    private Long courseId;
    public Enrollment() {} public Enrollment(Long id, Long userId, Long courseId){this.id=id;this.userId=userId;this.courseId=courseId;}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;} public void setUserId(Long userId){this.userId=userId;}
    public Long getCourseId(){return courseId;} public void setCourseId(Long courseId){this.courseId=courseId;}
}
