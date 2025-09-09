package com.mpt.journal.service;

import com.mpt.journal.model.StudyGroupModel;
import java.util.List;

public interface StudyGroupService {
    List<StudyGroupModel> findAll();
    StudyGroupModel findById(int id);
    StudyGroupModel add(StudyGroupModel group);
    StudyGroupModel update(StudyGroupModel group);
    void delete(int id);
    void logicalDelete(int id);
}



