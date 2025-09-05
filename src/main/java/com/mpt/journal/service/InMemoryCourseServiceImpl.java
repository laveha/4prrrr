package com.mpt.journal.service;

import com.mpt.journal.model.CourseModel;
import com.mpt.journal.repository.InMemoryCourseRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class InMemoryCourseServiceImpl implements CourseService {

    private final InMemoryCourseRepository courseRepository;

    public InMemoryCourseServiceImpl(InMemoryCourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseModel> findAllCourses() {
        return courseRepository.findAllCourses();
    }

    @Override
    public CourseModel findCourseById(int id) {
        return courseRepository.findCourseById(id);
    }

    @Override
    public CourseModel addCourse(CourseModel course) {
        return courseRepository.addCourse(course);
    }

    @Override
    public CourseModel updateCourse(CourseModel course) {
        return courseRepository.updateCourse(course);
    }

    @Override
    public void deleteCourse(int id) {
        courseRepository.deleteCourse(id);
    }

    @Override
    public void logicalDeleteCourse(int id) {
        courseRepository.logicalDeleteCourse(id);
    }

    @Override
    public void deleteCourses(Collection<Integer> ids, boolean logical) {
        courseRepository.deleteCourses(ids, logical);
    }

    @Override
    public List<CourseModel> searchByTitle(String title) {
        return courseRepository.searchByTitle(title);
    }

    @Override
    public List<CourseModel> filter(String title, String teacher, String description) {
        return courseRepository.filter(title, teacher, description);
    }
} 