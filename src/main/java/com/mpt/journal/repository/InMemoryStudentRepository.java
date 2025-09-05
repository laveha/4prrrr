package com.mpt.journal.repository;

import com.mpt.journal.model.StudentModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository

//Репозиторий отвечает за хранение и управление данными студентов в памяти. Он предоставляет методы для выполнения операций(обычные CRUD действия с данными)
public class InMemoryStudentRepository {
    private List<StudentModel> students = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1); // Генерация уникального ID

    public StudentModel addStudent(StudentModel student) {
        student.setId(idCounter.getAndIncrement()); // Установка уникального ID
        students.add(student);
        return student;
    }

    public StudentModel updateStudent(StudentModel student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return student;
            }
        }
        return null; // Студент не найден
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }

    public void logicalDeleteStudent(int id) {
        students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .ifPresent(s -> s.setDeleted(true));
    }

    public void deleteStudents(Collection<Integer> ids, boolean logical) {
        if (logical) {
            students.stream()
                    .filter(s -> ids.contains(s.getId()))
                    .forEach(s -> s.setDeleted(true));
        } else {
            students.removeIf(s -> ids.contains(s.getId()));
        }
    }

    public List<StudentModel> findAllStudents() {
        return students.stream().filter(s -> !s.isDeleted()).collect(Collectors.toList());
    }

    public List<StudentModel> findAllIncludingDeleted() {
        return new ArrayList<>(students);
    }

    public StudentModel findStudentById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<StudentModel> searchByName(String name) {
        String q = name == null ? "" : name.trim().toLowerCase();
        return students.stream()
                .filter(s -> !s.isDeleted())
                .filter(s -> s.getName() != null && s.getName().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<StudentModel> filter(String name, String lastName, String firstName) {
        String n = name == null ? null : name.trim().toLowerCase();
        String ln = lastName == null ? null : lastName.trim().toLowerCase();
        String fn = firstName == null ? null : firstName.trim().toLowerCase();
        return students.stream()
                .filter(s -> !s.isDeleted())
                .filter(s -> n == null || (s.getName() != null && s.getName().toLowerCase().contains(n)))
                .filter(s -> ln == null || (s.getLastName() != null && s.getLastName().toLowerCase().contains(ln)))
                .filter(s -> fn == null || (s.getFirstName() != null && s.getFirstName().toLowerCase().contains(fn)))
                .collect(Collectors.toList());
    }
}
