package com.mpt.journal.service;

import com.mpt.journal.model.EnrollmentModel;
import com.mpt.journal.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository repo;

    public EnrollmentServiceImpl(EnrollmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<EnrollmentModel> findAll() { return repo.findAll(); }

    @Override
    public EnrollmentModel findById(int id) { return repo.findById(id).orElse(null); }

    @Override
    public EnrollmentModel add(EnrollmentModel e) { e.setId(0); return repo.save(e); }

    @Override
    public EnrollmentModel update(EnrollmentModel e) { return repo.save(e); }

    @Override
    public void delete(int id) { repo.deleteById(id); }
}



