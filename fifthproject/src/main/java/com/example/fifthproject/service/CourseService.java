package com.example.fifthproject.service;

import com.example.fifthproject.model.CourseModel;

import java.util.List;

public interface CourseService {
    List<CourseModel> findAllCourses();
    CourseModel createCourse(CourseModel course);
    CourseModel updateCourse(CourseModel course);
    CourseModel findCourseById(Long id);
    void deleteCourse(Long id);
}

