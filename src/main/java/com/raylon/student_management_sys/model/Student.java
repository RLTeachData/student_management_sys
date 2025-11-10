package com.raylon.student_management_sys.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data // 透過 lombok 自動生成 getter/setter/toString/hashCode/equals
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer age;
    private String department;

    public Student(String name, Integer age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }
}
