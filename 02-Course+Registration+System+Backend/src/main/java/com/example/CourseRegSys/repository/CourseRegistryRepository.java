package com.example.CourseRegSys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CourseRegSys.model.CourseRegistry;

@Repository
public interface CourseRegistryRepository extends JpaRepository<CourseRegistry, Integer>{

}
