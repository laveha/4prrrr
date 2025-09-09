package com.mpt.journal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "enrollments")
public class EnrollmentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int studentId;
    private int courseId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_fk", referencedColumnName = "Id", insertable = false, updatable = false)
    private StudentModel student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_fk", referencedColumnName = "Id", insertable = false, updatable = false)
    private CourseModel course;

    public EnrollmentModel() {}

    public EnrollmentModel(int id, int studentId, int courseId) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public StudentModel getStudent() { return student; }
    public void setStudent(StudentModel student) { this.student = student; }
    public CourseModel getCourse() { return course; }
    public void setCourse(CourseModel course) { this.course = course; }
}


