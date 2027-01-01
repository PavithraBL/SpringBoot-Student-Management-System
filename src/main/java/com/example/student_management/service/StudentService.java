package com.example.student_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.student_management.repository.StudentRepository;
import com.example.student_management.entity.Student;

import com.example.student_management.exception.StudentNotFoundException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
      return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
    return studentRepository.findById(id)
        .orElseThrow(() -> new StudentNotFoundException(
            "Student not found with ID: " + id
        ));
}

    public Student saveStudent(Student student) {
      return studentRepository.save(student);
    }

    public void deleteStudent(Integer id) {
      Student student = studentRepository.findById(id)
        .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));

        studentRepository.delete(student);
    }

    public Student updateStudent(Integer id, Student updatedStudent) {
      Student student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id ));

      student.setMarks(updatedStudent.getMarks());

      return studentRepository.save(student);
    }
}