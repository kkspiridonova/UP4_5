package com.example.fifthproject.controller;

import com.example.fifthproject.model.StudentModel;
import com.example.fifthproject.service.AsyncService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/v1/api/async")
@Tag(name = "Async Operations")
public class AsyncController {

    @Autowired
    private AsyncService asyncService;

    @GetMapping("/students")
    @Operation(summary = "Получить всех студентов асинхронно")
    @ApiResponse(responseCode = "200")
    public CompletableFuture<ResponseEntity<List<StudentModel>>> getAllStudentsAsync() {
        return asyncService.getAllStudentsAsync()
                .thenApply(ResponseEntity::ok);
    }

    @GetMapping("/students/{id}")
    @Operation(summary = "Получить студента по ID асинхронно")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200"),
            @ApiResponse(responseCode = "404")
    })
    public CompletableFuture<ResponseEntity<StudentModel>> getStudentByIdAsync(@PathVariable Long id) {
        return asyncService.getStudentByIdAsync(id)
                .thenApply(ResponseEntity::ok);
    }

    @PostMapping("/process")
    @Operation(summary = "Обработать данные студента асинхронно")
    @ApiResponse(responseCode = "200")
    public CompletableFuture<ResponseEntity<String>> processStudentDataAsync(@RequestBody StudentModel student) {
        return asyncService.processStudentDataAsync(student)
                .thenApply(ResponseEntity::ok);
    }
}

