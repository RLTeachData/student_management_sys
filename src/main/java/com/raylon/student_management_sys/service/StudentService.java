package com.raylon.student_management_sys.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.raylon.student_management_sys.dto.StudentRequest;
import com.raylon.student_management_sys.dto.StudentResponse;
import com.raylon.student_management_sys.model.Student;
import com.raylon.student_management_sys.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(s -> new StudentResponse(s.getId(), s.getName(), s.getAge(), s.getDepartment()))
                .collect(Collectors.toList());
    }

    public StudentResponse addStudent(StudentRequest request) {
        Student student = new Student(request.getName(), request.getAge(), request.getDepartment());
        Student saved = studentRepository.save(student);
        return new StudentResponse(saved.getId(), saved.getName(), saved.getAge(), saved.getDepartment());
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public void deleteStudentsBatch(List<Long> ids) {
        List<Student> students = studentRepository.findAllById(ids);
        studentRepository.deleteAllInBatch(students);
    }

    public void updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        student.setName(request.getName());
        student.setAge(request.getAge());
        student.setDepartment(request.getDepartment());
        studentRepository.save(student);
    }
}
