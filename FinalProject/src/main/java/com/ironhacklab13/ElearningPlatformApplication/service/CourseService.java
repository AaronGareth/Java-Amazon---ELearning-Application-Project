package com.ironhacklab13.ElearningPlatformApplication.service;
import com.ironhacklab13.ElearningPlatformApplication.model.Course;
import java.util.List;
public interface CourseService { List<Course> findAll(); Course findById(Long id); Course create(Course c); Course update(Long id, Course c); void delete(Long id); }
