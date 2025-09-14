package com.example.fifthproject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
public class CourseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название курса не должно быть пустым")
    @Size(min = 3, max = 100, message = "Название курса должно быть от 3 до 100 символов")
    private String name;

    @NotBlank(message = "Описание курса не должно быть пустым")
    @Size(max = 500, message = "Описание курса не должно превышать 500 символов")
    private String description;

    @ManyToMany(mappedBy = "courses")
    private List<StudentModel> students;

    public CourseModel() {}

    public CourseModel(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<StudentModel> getStudents() {
        return students;
    }

    public void setStudents(List<StudentModel> students) {
        this.students = students;
    }
}

