package com.mpt.journal.controller;

import com.mpt.journal.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final StudentService studentService;
    private final CourseService courseService;
    private final StudyGroupService studyGroupService;
    private final StudentProfileService studentProfileService;
    private final EnrollmentService enrollmentService;
    private final TeacherService teacherService;

    public HomeController(StudentService studentService,
                          CourseService courseService,
                          StudyGroupService studyGroupService,
                          StudentProfileService studentProfileService,
                          EnrollmentService enrollmentService,
                          TeacherService teacherService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.studyGroupService = studyGroupService;
        this.studentProfileService = studentProfileService;
        this.enrollmentService = enrollmentService;
        this.teacherService = teacherService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("students", studentService.findAllStudent());
        model.addAttribute("courses", courseService.findAllCourses());
        model.addAttribute("groups", studyGroupService.findAll());
        model.addAttribute("profiles", studentProfileService.findAll());
        model.addAttribute("enrollments", enrollmentService.findAll());
        model.addAttribute("teachers", teacherService.findAll());
        return "dashboard";
    }
}