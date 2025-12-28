package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.Course;

public interface CourseService {
    Course saveCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseById(Long id);
    Course updateCourse(Long id, Course course);
    List<Course> getCoursesByInstructorId(Long instructorId);
    List<Course> getCoursesByLevel(String level);
    Page<Course> getCoursesByPage(Pageable pageable);
}
