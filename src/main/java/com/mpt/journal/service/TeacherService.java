package com.mpt.journal.service;

import com.mpt.journal.model.TeacherModel;
import java.util.List;

public interface TeacherService {
    List<TeacherModel> findAll();
    TeacherModel findById(int id);
    TeacherModel add(TeacherModel t);
    TeacherModel update(TeacherModel t);
    void delete(int id);
    void logicalDelete(int id);
}


