package com.mpt.journal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class StudentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private String Name;
    private String LastName;
    private String FirstName;
    private String MiddleName;
    private boolean Deleted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private StudyGroupModel group;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private StudentProfileModel profile;

    public StudentModel() {}

    public StudentModel(int id, String name, String lastName, String firstName, String middleName) {
        Id = id;
        Name = name;
        LastName = lastName;
        FirstName = firstName;
        MiddleName = middleName;
        Deleted = false;
    }

    public StudentModel(int id, String name, String lastName, String firstName, String middleName, boolean deleted) {
        Id = id;
        Name = name;
        LastName = lastName;
        FirstName = firstName;
        MiddleName = middleName;
        Deleted = deleted;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getMiddleName() {
        return MiddleName;
    }

    public void setMiddleName(String middleName) {
        MiddleName = middleName;
    }

    public boolean isDeleted() {
        return Deleted;
    }

    public void setDeleted(boolean deleted) {
        Deleted = deleted;
    }

    public StudyGroupModel getGroup() { return group; }
    public void setGroup(StudyGroupModel group) { this.group = group; }
    public StudentProfileModel getProfile() { return profile; }
    public void setProfile(StudentProfileModel profile) { this.profile = profile; }
}
