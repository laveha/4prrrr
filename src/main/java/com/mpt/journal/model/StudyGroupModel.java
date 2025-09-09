package com.mpt.journal.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "study_groups")
public class StudyGroupModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private boolean deleted;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = false)
    private Set<StudentModel> students = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id")
    private TeacherModel teacher;

    public StudyGroupModel() {}

    public StudyGroupModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isDeleted() { return deleted; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }
    public Set<StudentModel> getStudents() { return students; }
    public void setStudents(Set<StudentModel> students) { this.students = students; }
    public TeacherModel getTeacher() { return teacher; }
    public void setTeacher(TeacherModel teacher) { this.teacher = teacher; }
}


