package com.mpt.journal.controller;

import com.mpt.journal.model.StudentProfileModel;
import com.mpt.journal.service.StudentProfileService;
import com.mpt.journal.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentProfileController {

    private final StudentProfileService profileService;
    private final StudentService studentService;

    public StudentProfileController(StudentProfileService profileService, StudentService studentService) {
        this.profileService = profileService;
        this.studentService = studentService;
    }

    @GetMapping("/profiles")
    public String list(Model model) {
        model.addAttribute("profiles", profileService.findAll());
        model.addAttribute("students", studentService.findAllStudent());
        return "dashboard";
    }

    @PostMapping("/profiles/add")
    public String add(@RequestParam int studentId,
                      @RequestParam String email,
                      @RequestParam String phone,
                      @RequestParam(required = false) String returnTo) {
        StudentProfileModel p = new StudentProfileModel(0, studentId, email, phone);
        profileService.add(p);
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/profiles";
    }

    @PostMapping("/profiles/delete")
    public String delete(@RequestParam int id,
                         @RequestParam(required = false) String returnTo) {
        profileService.delete(id);
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/profiles";
    }
}


