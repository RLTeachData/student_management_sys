package com.raylon.student_management_sys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.raylon.student_management_sys.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
