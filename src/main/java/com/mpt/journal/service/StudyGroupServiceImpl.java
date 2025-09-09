package com.mpt.journal.service;

import com.mpt.journal.model.StudyGroupModel;
import com.mpt.journal.repository.StudyGroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudyGroupServiceImpl implements StudyGroupService {

    private final StudyGroupRepository repo;

    public StudyGroupServiceImpl(StudyGroupRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<StudyGroupModel> findAll() {
        return repo.findAll();
    }

    @Override
    public StudyGroupModel findById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public StudyGroupModel add(StudyGroupModel group) {
        group.setId(0);
        return repo.save(group);
    }

    @Override
    public StudyGroupModel update(StudyGroupModel group) {
        return repo.save(group);
    }

    @Override
    public void delete(int id) {
        repo.deleteById(id);
    }

    @Override
    public void logicalDelete(int id) {
        repo.findById(id).ifPresent(g -> { g.setDeleted(true); repo.save(g); });
    }
}



