package com.mpt.journal.service;


import com.mpt.journal.model.StudentModel;

import java.util.Collection;
import java.util.List;

public interface StudentService {
    public List<StudentModel> findAllStudent();
    public StudentModel findStudentById(int id);
    public StudentModel addStudent(StudentModel student);
    public StudentModel updateStudent(StudentModel student);
    public void deleteStudent(int id);
    public void logicalDeleteStudent(int id);
    public void deleteStudents(Collection<Integer> ids, boolean logical);
    public List<StudentModel> searchByName(String name);
    public List<StudentModel> filter(String name, String lastName, String firstName);
    public void assignGroup(int studentId, int groupId);
}
