package com.mpt.journal.controller;

import com.mpt.journal.model.StudyGroupModel;
import com.mpt.journal.service.StudyGroupService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudyGroupController {

    private final StudyGroupService service;

    public StudyGroupController(StudyGroupService service) {
        this.service = service;
    }

    @GetMapping("/groups")
    public String list(Model model) {
        model.addAttribute("groups", service.findAll());
        return "groupList";
    }

    @PostMapping("/groups/add")
    public String add(@RequestParam String name) {
        service.add(new StudyGroupModel(0, name));
        return "redirect:/groups";
    }

    @PostMapping("/groups/assign")
    public String assign(@RequestParam int studentId,
                         @RequestParam int groupId,
                         @RequestParam(required = false) String returnTo,
                         com.mpt.journal.service.StudentService studentService) {
        studentService.assignGroup(studentId, groupId);
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/groups";
    }

    @PostMapping("/groups/addWithTeacher")
    public String addWithTeacher(@RequestParam String name,
                                 @RequestParam int teacherId,
                                 @RequestParam(required = false) String returnTo,
                                 com.mpt.journal.repository.TeacherRepository teacherRepository) {
        var g = new com.mpt.journal.model.StudyGroupModel(0, name);
        teacherRepository.findById(teacherId).ifPresent(g::setTeacher);
        service.add(g);
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/groups";
    }

    @PostMapping("/groups/delete")
    public String delete(@RequestParam int id, @RequestParam(required = false) String returnTo,
                         @RequestParam(defaultValue = "false") boolean logical) {
        if (logical) service.logicalDelete(id); else service.delete(id);
        return returnTo != null && returnTo.equals("dashboard") ? "redirect:/dashboard" : "redirect:/groups";
    }
}



