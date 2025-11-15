package com.crud.crudoperation.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.crud.crudoperation.model.Student;
import com.crud.crudoperation.repository.StudentRepo;  // ⭐ Corrected import

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    StudentRepo repo;

    // Get All Students
    @GetMapping("/allStudent")
    public List<Student> getAllStudent() {
        return repo.findAll();
    }

    // Get Student By Id
    @GetMapping("/student/{id}")
    public Optional<Student> getStudentById(@PathVariable int id) {
        Optional<Student> student = repo.findById(id);
        return student;
    }

    // Add Student
    @PostMapping("/add")
    public void addStudentData(@RequestBody Student s) {
        repo.save(s);
    }

    // Delete Student
    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable int id) {
        Optional<Student> student = repo.findById(id);
        student.ifPresent(value -> repo.delete(value));
    }
}
