package com.mpt.journal.controller;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.service.StudentService;
import com.mpt.journal.service.CourseService;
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


//Основная бизнес-логика нашего проекта
@Controller
@Validated
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    private String redirectTo(String returnTo) {
        if (returnTo != null && returnTo.equals("dashboard")) {
            return "redirect:/dashboard";
        }
        return "redirect:/students";
    }

    @GetMapping("/students")
    public String getAllStudents(Model model) {
        model.addAttribute("students", studentService.findAllStudent()); // просто выгрузка студентов на экран
        return "studentList";
    }

    @GetMapping("/students/search")
    public String searchStudents(@RequestParam @NotBlank @Size(min = 1, max = 100) String name, Model model) {
        model.addAttribute("students", studentService.searchByName(name));
        return "studentList";
    }

    @GetMapping("/students/filter")
    public String filterStudents(@RequestParam(required = false) @Size(max = 100) String name,
                                 @RequestParam(required = false) @Size(max = 100) String lastName,
                                 @RequestParam(required = false) @Size(max = 100) String firstName,
                                 Model model) {
        model.addAttribute("students", studentService.filter(name, lastName, firstName));
        return "studentList";
    }

    @GetMapping("/dashboard/students/search")
    public String searchStudentsInDashboard(@RequestParam @NotBlank @Size(min = 1, max = 100) String name, Model model) {
        model.addAttribute("students", studentService.searchByName(name));
        model.addAttribute("courses", courseService.findAllCourses());
        return "dashboard";
    }

    @GetMapping("/dashboard/students/filter")
    public String filterStudentsInDashboard(@RequestParam(required = false) @Size(max = 100) String name,
                                           @RequestParam(required = false) @Size(max = 100) String lastName,
                                           @RequestParam(required = false) @Size(max = 100) String firstName,
                                           Model model) {
        model.addAttribute("students", studentService.filter(name, lastName, firstName));
        model.addAttribute("courses", courseService.findAllCourses());
        return "dashboard";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam @NotBlank @Size(max = 100) String name,
                             @RequestParam @NotBlank @Size(max = 100) String lastName,
                             @RequestParam @NotBlank @Size(max = 100) String firstName,
                             @RequestParam @NotBlank @Size(max = 100) String middleName,
                             @RequestParam(required = false) String returnTo) {
        StudentModel newStudent = new StudentModel(0, name, lastName, firstName, middleName); // тут мы получаем данные с главных полей, id задается автоматически из нашего репозитория
        studentService.addStudent(newStudent); // добавление студента в оперативную память(после перезапуска проекта, все данные стираются)
        return redirectTo(returnTo); // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/update")
    public String updateStudent(@RequestParam int id,
                                @RequestParam @NotBlank @Size(max = 100) String name,
                                @RequestParam @NotBlank @Size(max = 100) String lastName,
                                @RequestParam @NotBlank @Size(max = 100) String firstName,
                                @RequestParam @NotBlank @Size(max = 100) String middleName,
                                @RequestParam(required = false) String returnTo) {
        StudentModel updatedStudent = new StudentModel(id, name, lastName, firstName, middleName); // Получаем новые данные из полей для обновления
        studentService.updateStudent(updatedStudent); // Ссылаемся на наш сервис для обновления по id
        return redirectTo(returnTo); // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/delete")
    public String deleteStudent(@RequestParam int id,
                                @RequestParam(defaultValue = "false") boolean logical,
                                @RequestParam(required = false) String returnTo) {
        if (logical) {
            studentService.logicalDeleteStudent(id);
        } else {
            studentService.deleteStudent(id); // Ссылаемся на наш сервис для удаления по id
        }
        return redirectTo(returnTo); // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/deleteMany")
    public String deleteMany(@RequestParam(name = "ids") List<Integer> ids,
                             @RequestParam(defaultValue = "false") boolean logical,
                             @RequestParam(required = false) String returnTo) {
        studentService.deleteStudents(ids, logical);
        return redirectTo(returnTo);
    }
}
