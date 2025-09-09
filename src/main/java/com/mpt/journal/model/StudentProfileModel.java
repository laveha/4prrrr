package com.mpt.journal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student_profiles")
public class StudentProfileModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int studentId;

    @OneToOne
    @JoinColumn(name = "student_fk", referencedColumnName = "Id", insertable = false, updatable = false)
    private StudentModel student;
    private String email;
    private String phone;

    public StudentProfileModel() {}

    public StudentProfileModel(int id, int studentId, String email, String phone) {
        this.id = id;
        this.studentId = studentId;
        this.email = email;
        this.phone = phone;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public StudentModel getStudent() { return student; }
    public void setStudent(StudentModel student) { this.student = student; }
}


