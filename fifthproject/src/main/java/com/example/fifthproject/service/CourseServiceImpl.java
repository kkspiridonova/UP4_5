package com.example.fifthproject.service;

import com.example.fifthproject.exception.ResourceNotFoundException;
import com.example.fifthproject.model.CourseModel;
import com.example.fifthproject.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;

    public CourseServiceImpl(CourseRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<CourseModel> findAllCourses() {
        return repository.findAll();
    }

    @Override
    public CourseModel createCourse(CourseModel course) {
        return repository.save(course);
    }

    @Override
    public CourseModel updateCourse(CourseModel course) {
        return repository.save(course);
    }

    @Override
    public CourseModel findCourseById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с ID " + id + " не найден"));
    }

    @Override
    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }
}
