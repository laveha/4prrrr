package com.mpt.journal.service;

import com.mpt.journal.model.StudentProfileModel;
import java.util.List;

public interface StudentProfileService {
    List<StudentProfileModel> findAll();
    StudentProfileModel findById(int id);
    StudentProfileModel add(StudentProfileModel profile);
    StudentProfileModel update(StudentProfileModel profile);
    void delete(int id);
}



