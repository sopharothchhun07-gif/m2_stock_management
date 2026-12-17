package kh.edu.istad.myproject.controller;

import jakarta.validation.Valid;
import kh.edu.istad.myproject.model.Course;
import kh.edu.istad.myproject.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {
    @Valid

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public Page<Course> getAllCourses(Pageable pageable) {
        return courseService.getAllCourses(pageable);
    }
}

