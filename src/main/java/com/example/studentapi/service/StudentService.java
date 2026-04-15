package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // GET all students
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // GET by ID
    public Student getStudentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // SAVE (POST + PUT)
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // DELETE
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}