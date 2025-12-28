package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Course;

@RestController
@RequestMapping("/api/CourseController")
public class CourseController {

    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return course;
    }
}
