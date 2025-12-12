package com.luceduce.luce_duce_backend.repository;

import com.luceduce.luce_duce_backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {}
