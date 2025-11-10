package com.raylon.student_management_sys.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.raylon.student_management_sys.dto.StudentRequest;
import com.raylon.student_management_sys.dto.StudentResponse;
import com.raylon.student_management_sys.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/students")
@CrossOrigin
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "取得所有學生", description = "查詢學生資料清單")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "查詢成功")
    })
    @GetMapping
    public List<StudentResponse> getStudents() {
        return studentService.getAllStudents();
    }

    @Operation(summary = "新增學生", description = "建立一筆新的學生資料")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "新增成功"),
            @ApiResponse(responseCode = "400", description = "請求格式錯誤")
    })
    @PostMapping
    public StudentResponse addStudent(@RequestBody StudentRequest request) {
        return studentService.addStudent(request);
    }
}
