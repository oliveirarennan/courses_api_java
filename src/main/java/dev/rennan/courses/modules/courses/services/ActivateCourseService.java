package dev.rennan.courses.modules.courses.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.rennan.courses.exceptions.CourseNotFoundException;
import dev.rennan.courses.modules.courses.entities.CourseEntity;
import dev.rennan.courses.modules.courses.repositories.CourseRepository;

@Service

public class ActivateCourseService {

    @Autowired
    private CourseRepository courseRepository;

    public CourseEntity execute(UUID id) {
        var course = this.courseRepository.findById(id).orElseThrow(() -> new CourseNotFoundException());

        course.setActive(!course.getActive());

        return this.courseRepository.save(course);

    }

}
