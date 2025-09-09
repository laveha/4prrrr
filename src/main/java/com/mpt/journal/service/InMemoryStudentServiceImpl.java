package com.mpt.journal.service;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


//Сервисный слой отвечает за бизнес-логику приложения. Он использует репозиторий для выполнения операций с данными и может включать дополнительные проверки или преобразования данных
//так же мы тут можем настроить инкапсуляцию
//А если простыми словами тут происходит разделенние запросов от контроллера к сервису
@Service
public class InMemoryStudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public InMemoryStudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return studentRepository.findAll()
                .stream()
                .filter(s -> !s.isDeleted())
                .collect(Collectors.toList());
    }

    @Override
    public StudentModel findStudentById(int id) {
        Optional<StudentModel> found = studentRepository.findById(id);
        return found.orElse(null);
    }

    @Override
    public StudentModel addStudent(StudentModel student) {
        student.setId(0);
        return studentRepository.save(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    @Override
    public void logicalDeleteStudent(int id) {
        studentRepository.findById(id).ifPresent(s -> {
            s.setDeleted(true);
            studentRepository.save(s);
        });
    }

    @Override
    public void deleteStudents(Collection<Integer> ids, boolean logical) {
        if (logical) {
            ids.forEach(this::logicalDeleteStudent);
        } else {
            ids.forEach(studentRepository::deleteById);
        }
    }

    @Override
    public List<StudentModel> searchByName(String name) {
        String q = name == null ? "" : name.trim().toLowerCase();
        return studentRepository.findAll().stream()
                .filter(s -> !s.isDeleted())
                .filter(s -> s.getName() != null && s.getName().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentModel> filter(String name, String lastName, String firstName) {
        String n = name == null ? null : name.trim().toLowerCase();
        String ln = lastName == null ? null : lastName.trim().toLowerCase();
        String fn = firstName == null ? null : firstName.trim().toLowerCase();
        return studentRepository.findAll().stream()
                .filter(s -> !s.isDeleted())
                .filter(s -> n == null || (s.getName() != null && s.getName().toLowerCase().contains(n)))
                .filter(s -> ln == null || (s.getLastName() != null && s.getLastName().toLowerCase().contains(ln)))
                .filter(s -> fn == null || (s.getFirstName() != null && s.getFirstName().toLowerCase().contains(fn)))
                .collect(Collectors.toList());
    }

    @Override
    public void assignGroup(int studentId, int groupId) {
        studentRepository.findById(studentId).ifPresent(s -> {
            s.setGroup(new com.mpt.journal.model.StudyGroupModel(groupId, null));
            studentRepository.save(s);
        });
    }
}
