package com.mpt.journal.service;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InMemoryCourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public InMemoryCourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseModel> findAllCourses() {
        return courseRepository.findAll()
                .stream()
                .filter(c -> !c.isDeleted())
                .collect(Collectors.toList());
    }

    @Override
    public CourseModel findCourseById(int id) {
        Optional<CourseModel> found = courseRepository.findById(id);
        return found.orElse(null);
    }

    @Override
    public CourseModel addCourse(CourseModel course) {
        course.setId(0);
        return courseRepository.save(course);
    }

    @Override
    public CourseModel updateCourse(CourseModel course) {
        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(int id) {
        courseRepository.deleteById(id);
    }

    @Override
    public void logicalDeleteCourse(int id) {
        courseRepository.findById(id).ifPresent(c -> {
            c.setDeleted(true);
            courseRepository.save(c);
        });
    }

    @Override
    public void deleteCourses(Collection<Integer> ids, boolean logical) {
        if (logical) {
            ids.forEach(this::logicalDeleteCourse);
        } else {
            ids.forEach(courseRepository::deleteById);
        }
    }

    @Override
    public List<CourseModel> searchByTitle(String title) {
        String q = title == null ? "" : title.trim().toLowerCase();
        return courseRepository.findAll().stream()
                .filter(c -> !c.isDeleted())
                .filter(c -> c.getTitle() != null && c.getTitle().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseModel> filter(String title, String teacher, String description) {
        String t = title == null ? null : title.trim().toLowerCase();
        String te = teacher == null ? null : teacher.trim().toLowerCase();
        String d = description == null ? null : description.trim().toLowerCase();
        return courseRepository.findAll().stream()
                .filter(c -> !c.isDeleted())
                .filter(c -> t == null || (c.getTitle() != null && c.getTitle().toLowerCase().contains(t)))
                .filter(c -> te == null || (c.getTeacher() != null && c.getTeacher().toLowerCase().contains(te)))
                .filter(c -> d == null || (c.getDescription() != null && c.getDescription().toLowerCase().contains(d)))
                .collect(Collectors.toList());
    }
} 