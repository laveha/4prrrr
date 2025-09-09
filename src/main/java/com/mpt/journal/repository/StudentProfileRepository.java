package com.mpt.journal.repository;

import com.mpt.journal.model.StudentProfileModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentProfileRepository extends JpaRepository<StudentProfileModel, Integer> {
}



