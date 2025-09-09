package com.mpt.journal.controller;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.service.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TeacherController {

    private final TeacherService service;

    public TeacherController(TeacherService service) { this.service = service; }

    @GetMapping("/teachers")
    public String list(Model model) {
        model.addAttribute("teachers", service.findAll());
        return "dashboard";
    }

    @PostMapping("/teachers/add")
    public String add(@RequestParam String fullName,
                      @RequestParam String email,
                      @RequestParam(required = false) String returnTo) {
        service.add(new TeacherModel(0, fullName, email));
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/teachers";
    }

    @PostMapping("/teachers/delete")
    public String delete(@RequestParam int id,
                         @RequestParam(required = false) String returnTo,
                         @RequestParam(defaultValue = "false") boolean logical) {
        if (logical) service.logicalDelete(id); else service.delete(id);
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/teachers";
    }
}


