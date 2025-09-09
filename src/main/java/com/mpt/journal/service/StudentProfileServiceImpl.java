package com.mpt.journal.service;

import com.mpt.journal.model.StudentProfileModel;
import com.mpt.journal.repository.StudentProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository repo;

    public StudentProfileServiceImpl(StudentProfileRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<StudentProfileModel> findAll() { return repo.findAll(); }

    @Override
    public StudentProfileModel findById(int id) { return repo.findById(id).orElse(null); }

    @Override
    public StudentProfileModel add(StudentProfileModel profile) { profile.setId(0); return repo.save(profile); }

    @Override
    public StudentProfileModel update(StudentProfileModel profile) { return repo.save(profile); }

    @Override
    public void delete(int id) { repo.deleteById(id); }
}



