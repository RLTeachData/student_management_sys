package com.raylon.student_management_sys.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class StudentResponse {
    private Long id;
    private String name;
    private Integer age;
    private String department;
}
