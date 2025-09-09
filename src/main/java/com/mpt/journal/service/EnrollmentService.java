package com.mpt.journal.service;

import com.mpt.journal.model.EnrollmentModel;
import java.util.List;

public interface EnrollmentService {
    List<EnrollmentModel> findAll();
    EnrollmentModel findById(int id);
    EnrollmentModel add(EnrollmentModel e);
    EnrollmentModel update(EnrollmentModel e);
    void delete(int id);
}



