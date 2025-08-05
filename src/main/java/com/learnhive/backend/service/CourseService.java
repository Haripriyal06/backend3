//package com.learnhive.backend.service;
//
//import com.learnhive.backend.model.Course;
//import com.learnhive.backend.repository.CourseRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Service;
//import org.springframework.web.server.ResponseStatusException;
//
//import java.util.List;
//
//@Service
//public class CourseService {
//
//    @Autowired
//    private CourseRepository courseRepository;
//
////    @Autowired
////    private UserRepository userRepository;
//
//    // Get all courses a user is enrolled in
////    public List<Course> getCoursesForUser(String username) {
////        User user = userRepository.findByUsername(username)
////                .orElseThrow(() -> new RuntimeException("User not found"));
////
////        return courseRepository.findCoursesByUser(user);
////    }
//
//    // Get a course by its ID (used in CourseDetail page)
//    public Course getCourseById(Long id) {
//        return courseRepository.findById(id)
//                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with ID: " + id));
//    }
//
//    // Add this method to fix the error
//    public List<Course> getAllCourses() {
//        return courseRepository.findAll();
//    }
//
//    // Optional: save course (admin functionality)
//    public Course saveCourse(Course course) {
//        return courseRepository.save(course);
//    }
//
//    // Optional: delete course
//    public void deleteCourse(Long id) {
//        courseRepository.deleteById(id);
//    }
//
//}



package com.learnhive.backend.service;

import com.learnhive.backend.model.Course;
import com.learnhive.backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        System.out.println("DEBUG: DB returned " + courses.size() + " courses.");
        return courses;
    }

    public Course getCourseById(Long id) {
        Optional<Course> course = courseRepository.findById(id);
        return course.orElse(null);
    }
}
