package com.mpt.journal.model;

public class CourseModel {
    private int Id;
    private String Title;
    private String Teacher;
    private String Description;
    private boolean Deleted;

    public CourseModel(int id, String title, String teacher, String description) {
        Id = id;
        Title = title;
        Teacher = teacher;
        Description = description;
        Deleted = false;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getTeacher() {
        return Teacher;
    }

    public void setTeacher(String teacher) {
        Teacher = teacher;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public boolean isDeleted() {
        return Deleted;
    }

    public void setDeleted(boolean deleted) {
        Deleted = deleted;
    }
} 