package com.ironhacklab13.ElearningPlatformApplication.service.impl;

import com.ironhacklab13.ElearningPlatformApplication.exception.ResourceNotFoundException;
import com.ironhacklab13.ElearningPlatformApplication.model.Course;
import com.ironhacklab13.ElearningPlatformApplication.model.Instructor;
import com.ironhacklab13.ElearningPlatformApplication.repository.CourseRepository;
import com.ironhacklab13.ElearningPlatformApplication.repository.UserRepository;
import com.ironhacklab13.ElearningPlatformApplication.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Override
    public Course findById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found: " + id));
    }

    @Override
    public Course create(Course c) {
        // Resolve the instructor reference from the database
        if (c.getInstructor() == null || c.getInstructor().getId() == null) {
            throw new IllegalArgumentException("Instructor ID is required");
        }
        Instructor instructor = (Instructor) userRepository.findById(c.getInstructor().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found: " + c.getInstructor().getId()));
        c.setInstructor(instructor);
        return courseRepository.save(c);
    }

    @Override
    public Course update(Long id, Course u) {
        Course existing = findById(id);
        if (u.getTitle() != null) {
            existing.setTitle(u.getTitle());
        }
        if (u.getDescription() != null) {
            existing.setDescription(u.getDescription());
        }
        if (u.getPrice() != null) {
            existing.setPrice(u.getPrice());
        }
        return courseRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        courseRepository.delete(findById(id));
    }
}
