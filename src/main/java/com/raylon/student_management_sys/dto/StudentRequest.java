package com.raylon.student_management_sys.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class StudentRequest {
    private String name;
    private Integer age;
    private String department;
}
