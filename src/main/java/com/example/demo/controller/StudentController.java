package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping(value = "/")
    public String home(Model model){
        model.addAttribute("students", studentService.getStudentList());
        model.addAttribute("student", new Student());
        return "home";
    }

    @PostMapping("/student")
    public String studentAdd(Student student){
        studentService.addStudent(student);
        return "redirect:/";
    }

}
