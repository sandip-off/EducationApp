package com.demo.eduapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.eduapp.model.Student;
import com.demo.eduapp.repository.StudentRepository;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepo;

    // Show all students
    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        return "students"; // points to students.html
    }

    // Add a student
    @PostMapping("/students/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam int age,
                             @RequestParam String studentClass) {
        Student s = new Student();
        s.setName(name);
        s.setAge(age);
        s.setStudentClass(studentClass);
        studentRepo.save(s);
        return "redirect:/students"; // refresh student list
    }
}
/*@GetMapping("/students") → shows all students.

@PostMapping("/students/add") → saves new student into DB.*/