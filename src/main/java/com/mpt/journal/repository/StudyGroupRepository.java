package com.mpt.journal.repository;

import com.mpt.journal.model.StudyGroupModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudyGroupRepository extends JpaRepository<StudyGroupModel, Integer> {
}



