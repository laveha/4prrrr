package com.mpt.journal.controller;

import com.mpt.journal.service.CourseService;
import com.mpt.journal.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final StudentService studentService;
    private final CourseService courseService;

    public HomeController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("students", studentService.findAllStudent());
        model.addAttribute("courses", courseService.findAllCourses());
        return "dashboard";
    }
} 