package com.example.fifthproject.service;

import com.example.fifthproject.model.StudentModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class AsyncService {

    @Autowired
    private StudentService studentService;

    @Async("taskExecutor")
    public CompletableFuture<List<StudentModel>> getAllStudentsAsync() {
        try {
            Thread.sleep(2000);
            List<StudentModel> students = studentService.findAllStudent();
            return CompletableFuture.completedFuture(students);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return CompletableFuture.failedFuture(e);
        }
    }

    @Async("taskExecutor")
    public CompletableFuture<StudentModel> getStudentByIdAsync(Long id) {
        try {
            Thread.sleep(1000);
            StudentModel student = studentService.findStudentById(id);
            return CompletableFuture.completedFuture(student);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return CompletableFuture.failedFuture(e);
        }
    }

    @Async("taskExecutor")
    public CompletableFuture<String> processStudentDataAsync(StudentModel student) {
        try {
            Thread.sleep(1500);
            String result = "Обработаны данные студента: " + student.getName() + " (" + student.getEmail() + ")";
            return CompletableFuture.completedFuture(result);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return CompletableFuture.failedFuture(e);
        }
    }
}

