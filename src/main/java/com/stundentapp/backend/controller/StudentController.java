package com.stundentapp.backend.controller;

import com.stundentapp.backend.model.Student;
import com.stundentapp.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/addstudent")
    public String getMethodName() {
        Student student = new Student();
        student.setName("sampath");
        student.setAge(20);
        studentRepository.save(student);    
        return student.toString()+" Added Successfully";
    }


    @GetMapping("/getstudents")
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}