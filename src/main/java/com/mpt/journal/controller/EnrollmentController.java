package com.mpt.journal.controller;

import com.mpt.journal.model.EnrollmentModel;
import com.mpt.journal.service.CourseService;
import com.mpt.journal.service.EnrollmentService;
import com.mpt.journal.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentController(EnrollmentService enrollmentService, StudentService studentService, CourseService courseService) {
        this.enrollmentService = enrollmentService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping("/enrollments")
    public String list(Model model) {
        model.addAttribute("enrollments", enrollmentService.findAll());
        model.addAttribute("students", studentService.findAllStudent());
        model.addAttribute("courses", courseService.findAllCourses());
        return "dashboard";
    }

    @PostMapping("/enrollments/add")
    public String add(@RequestParam int studentId,
                      @RequestParam int courseId,
                      @RequestParam(required = false) String returnTo) {
        enrollmentService.add(new EnrollmentModel(0, studentId, courseId));
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/enrollments";
    }

    @PostMapping("/enrollments/delete")
    public String delete(@RequestParam int id,
                         @RequestParam(required = false) String returnTo) {
        enrollmentService.delete(id);
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/enrollments";
    }
}


