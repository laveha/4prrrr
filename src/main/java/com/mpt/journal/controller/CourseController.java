package com.mpt.journal.controller;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.service.CourseService;
import com.mpt.journal.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Controller
@Validated
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentService studentService;

    private String redirectTo(String returnTo) {
        if (returnTo != null && returnTo.equals("dashboard")) {
            return "redirect:/dashboard";
        }
        return "redirect:/courses";
    }

    @GetMapping("/courses")
    public String getAllCourses(Model model) {
        model.addAttribute("courses", courseService.findAllCourses());
        return "courseList";
    }

    @GetMapping("/courses/search")
    public String searchCourses(@RequestParam @NotBlank @Size(min = 1, max = 100) String title, Model model) {
        model.addAttribute("courses", courseService.searchByTitle(title));
        return "courseList";
    }

    @GetMapping("/courses/filter")
    public String filterCourses(@RequestParam(required = false) @Size(max = 100) String title,
                                @RequestParam(required = false) @Size(max = 100) String teacher,
                                @RequestParam(required = false) @Size(max = 200) String description,
                                Model model) {
        model.addAttribute("courses", courseService.filter(title, teacher, description));
        return "courseList";
    }

    @GetMapping("/dashboard/courses/search")
    public String searchCoursesInDashboard(@RequestParam @NotBlank @Size(min = 1, max = 100) String title, Model model) {
        model.addAttribute("students", studentService.findAllStudent());
        model.addAttribute("courses", courseService.searchByTitle(title));
        return "dashboard";
    }

    @GetMapping("/dashboard/courses/filter")
    public String filterCoursesInDashboard(@RequestParam(required = false) @Size(max = 100) String title,
                                          @RequestParam(required = false) @Size(max = 100) String teacher,
                                          @RequestParam(required = false) @Size(max = 200) String description,
                                          Model model) {
        model.addAttribute("students", studentService.findAllStudent());
        model.addAttribute("courses", courseService.filter(title, teacher, description));
        return "dashboard";
    }

    @PostMapping("/courses/add")
    public String addCourse(@RequestParam @NotBlank @Size(max = 100) String title,
                            @RequestParam @NotBlank @Size(max = 100) String teacher,
                            @RequestParam @NotBlank @Size(max = 200) String description,
                            @RequestParam(required = false) String returnTo) {
        CourseModel course = new CourseModel(0, title, teacher, description);
        courseService.addCourse(course);
        return redirectTo(returnTo);
    }

    @PostMapping("/courses/update")
    public String updateCourse(@RequestParam int id,
                               @RequestParam @NotBlank @Size(max = 100) String title,
                               @RequestParam @NotBlank @Size(max = 100) String teacher,
                               @RequestParam @NotBlank @Size(max = 200) String description,
                               @RequestParam(required = false) String returnTo) {
        CourseModel course = new CourseModel(id, title, teacher, description);
        courseService.updateCourse(course);
        return redirectTo(returnTo);
    }

    @PostMapping("/courses/delete")
    public String deleteCourse(@RequestParam int id,
                               @RequestParam(defaultValue = "false") boolean logical,
                               @RequestParam(required = false) String returnTo) {
        if (logical) {
            courseService.logicalDeleteCourse(id);
        } else {
            courseService.deleteCourse(id);
        }
        return redirectTo(returnTo);
    }

    @PostMapping("/courses/deleteMany")
    public String deleteMany(@RequestParam(name = "ids") List<Integer> ids,
                             @RequestParam(defaultValue = "false") boolean logical,
                             @RequestParam(required = false) String returnTo) {
        courseService.deleteCourses(ids, logical);
        return redirectTo(returnTo);
    }
} 