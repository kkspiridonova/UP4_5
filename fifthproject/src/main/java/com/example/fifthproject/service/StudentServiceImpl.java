package com.example.fifthproject.service;

import com.example.fifthproject.exception.ResourceNotFoundException;
import com.example.fifthproject.model.StudentModel;
import com.example.fifthproject.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return repository.findAll();
    }

    @Override
    public StudentModel createStudent(StudentModel student) {
        return repository.save(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return repository.save(student);
    }

    @Override
    public StudentModel findStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с ID " + id + " не найден"));
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}