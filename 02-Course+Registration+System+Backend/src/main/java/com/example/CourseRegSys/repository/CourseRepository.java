package com.example.CourseRegSys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CourseRegSys.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, String>{

}
