package com.example.CourseRegSys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRegSys.model.Course;
import com.example.CourseRegSys.model.CourseRegistry;
import com.example.CourseRegSys.repository.CourseRegistryRepository;
import com.example.CourseRegSys.repository.CourseRepository;

@Service
public class CourseService {
	 
	@Autowired
	CourseRepository courseRepository;
	
	@Autowired
	CourseRegistryRepository courseRegistryRepository;

	public List<Course> availableCourses() {
		// TODO Auto-generated method stub
		return courseRepository.findAll();
	}

	public List<CourseRegistry> enrolledStudents() {
		// TODO Auto-generated method stub
		return courseRegistryRepository.findAll();
	}
	

	public void enrollCourse(String name, String emailId, String courseName) {
		// TODO Auto-generated method stub
		CourseRegistry courseRegistry = new CourseRegistry(name,emailId,courseName);
		courseRegistryRepository.save(courseRegistry);
	}

	public void deleteCourse(int id) {
		 if (courseRegistryRepository.existsById(id)) {
	            courseRegistryRepository.deleteById(id);
	        } else {
	            throw new RuntimeException("Course with ID " + id + " not found");
	        }
		
	}

}
