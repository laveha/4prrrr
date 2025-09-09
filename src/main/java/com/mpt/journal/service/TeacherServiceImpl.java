package com.mpt.journal.service;

import com.mpt.journal.model.TeacherModel;
import com.mpt.journal.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository repo;

    public TeacherServiceImpl(TeacherRepository repo) { this.repo = repo; }

    @Override
    public List<TeacherModel> findAll() { return repo.findAll(); }

    @Override
    public TeacherModel findById(int id) { return repo.findById(id).orElse(null); }

    @Override
    public TeacherModel add(TeacherModel t) { t.setId(0); return repo.save(t); }

    @Override
    public TeacherModel update(TeacherModel t) { return repo.save(t); }

    @Override
    public void delete(int id) { repo.deleteById(id); }

    @Override
    public void logicalDelete(int id) { repo.findById(id).ifPresent(x -> { x.setDeleted(true); repo.save(x); }); }
}


