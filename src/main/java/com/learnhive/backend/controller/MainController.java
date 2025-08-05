package com.learnhive.backend.controller;

import com.learnhive.backend.dto.AuthResponse;
import com.learnhive.backend.dto.LoginRequest;
import com.learnhive.backend.dto.SignupRequest;
import com.learnhive.backend.model.Course;
import com.learnhive.backend.service.AuthService;
import com.learnhive.backend.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow frontend to access API
public class MainController {

    static {
        System.out.println("📣 MainController loaded!");
    }

    @Autowired
    private CourseService courseService;

    @Autowired
    private AuthService authService;

    // === Auth Endpoints ===

    @PostMapping("/auth/signup")
    public AuthResponse registerUser(@RequestBody SignupRequest signupRequest) {
        return authService.signup(signupRequest);
    }

    @PostMapping("/auth/login")
    public AuthResponse loginUser(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

    // === Course Endpoints ===

    @GetMapping("/courses/ping")
    public String ping() {
        return "CourseController is active!";
    }

    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        System.out.println("Fetched " + courses.size() + " courses from service");
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseById(id);
        System.out.println("course fetched {}");
        return ResponseEntity.ok(course);
    }
}
