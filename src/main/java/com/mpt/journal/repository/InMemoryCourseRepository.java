package com.mpt.journal.repository;

import com.mpt.journal.model.CourseModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository
public class InMemoryCourseRepository {
    private List<CourseModel> courses = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public CourseModel addCourse(CourseModel course) {
        course.setId(idCounter.getAndIncrement());
        courses.add(course);
        return course;
    }

    public CourseModel updateCourse(CourseModel course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == course.getId()) {
                courses.set(i, course);
                return course;
            }
        }
        return null;
    }

    public void deleteCourse(int id) {
        courses.removeIf(c -> c.getId() == id);
    }

    public void logicalDeleteCourse(int id) {
        courses.stream().filter(c -> c.getId() == id).findFirst().ifPresent(c -> c.setDeleted(true));
    }

    public void deleteCourses(Collection<Integer> ids, boolean logical) {
        if (logical) {
            courses.stream().filter(c -> ids.contains(c.getId())).forEach(c -> c.setDeleted(true));
        } else {
            courses.removeIf(c -> ids.contains(c.getId()));
        }
    }

    public List<CourseModel> findAllCourses() {
        return courses.stream().filter(c -> !c.isDeleted()).collect(Collectors.toList());
    }

    public CourseModel findCourseById(int id) {
        return courses.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public List<CourseModel> searchByTitle(String title) {
        String q = title == null ? "" : title.trim().toLowerCase();
        return courses.stream()
                .filter(c -> !c.isDeleted())
                .filter(c -> c.getTitle() != null && c.getTitle().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<CourseModel> filter(String title, String teacher, String description) {
        String t = title == null ? null : title.trim().toLowerCase();
        String teach = teacher == null ? null : teacher.trim().toLowerCase();
        String d = description == null ? null : description.trim().toLowerCase();
        return courses.stream()
                .filter(c -> !c.isDeleted())
                .filter(c -> t == null || (c.getTitle() != null && c.getTitle().toLowerCase().contains(t)))
                .filter(c -> teach == null || (c.getTeacher() != null && c.getTeacher().toLowerCase().contains(teach)))
                .filter(c -> d == null || (c.getDescription() != null && c.getDescription().toLowerCase().contains(d)))
                .collect(Collectors.toList());
    }
} 