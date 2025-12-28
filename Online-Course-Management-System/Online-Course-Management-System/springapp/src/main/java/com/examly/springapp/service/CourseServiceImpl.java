package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepo courseRepo;

    @Override
    public Course saveCourse(Course course) {
        return courseRepo.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepo.findById(id).orElse(null);
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        return courseRepo.findById(id).map(existing -> {
            existing.setCourseName(course.getCourseName());
            existing.setDescription(course.getDescription());
            existing.setDuration(course.getDuration());
            existing.setPrice(course.getPrice());
            existing.setLevel(course.getLevel());
            existing.setInstructor(course.getInstructor());
            return courseRepo.save(existing);
        }).orElse(null);
    }

    @Override
    public List<Course> getCoursesByInstructorId(Long instructorId) {
        return courseRepo.findByInstructorInstructorId(instructorId);
    }

    @Override
    public List<Course> getCoursesByLevel(String level) {
        return courseRepo.findByLevel(level);
    }

    @Override
    public Page<Course> getCoursesByPage(Pageable pageable) {
        return courseRepo.findAll(pageable);
    }
}
