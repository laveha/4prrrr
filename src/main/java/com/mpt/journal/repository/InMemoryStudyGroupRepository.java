package com.mpt.journal.repository;

import com.mpt.journal.model.StudyGroupModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryStudyGroupRepository {
    private final List<StudyGroupModel> groups = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public List<StudyGroupModel> findAll() { return new ArrayList<>(groups); }

    public StudyGroupModel add(StudyGroupModel g) {
        g.setId(idCounter.getAndIncrement());
        groups.add(g);
        return g;
    }

    public void delete(int id) { groups.removeIf(x -> x.getId() == id); }
}



