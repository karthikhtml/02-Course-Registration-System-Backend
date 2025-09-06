package com.example.CourseRegSys.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CourseRegSys.model.Course;
import com.example.CourseRegSys.model.CourseRegistry;
import com.example.CourseRegSys.service.CourseService;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {
 
	@Autowired
	CourseService courseService;
	
	@GetMapping("courses")
	public List<Course> availableCourses(){
		 return courseService.availableCourses();
	}
	
	@GetMapping("courses/enrolled")
	public List<CourseRegistry> enrolledStudents(){
		return courseService.enrolledStudents();
	}
	
	@PostMapping("courses/register")
	public String enrollCourse(@RequestParam("name") String name,
			                   @RequestParam("emailId") String emailId, 
			                   @RequestParam("courseName") String courseName) {
		courseService.enrollCourse(name,emailId,courseName);
		 
		return "Congradulations "+ name + "your enrollment successful for "+ courseName  ;
	}
	
	@DeleteMapping("courses/delete/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable int id ) {
		courseService.deleteCourse(id);
		return ResponseEntity.ok("Course with ID " + id + " deleted successfully!");
	}
}


