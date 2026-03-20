package dev.rennan.courses.modules.courses.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.rennan.courses.exceptions.CourseAlreadyExistsException;
import dev.rennan.courses.modules.courses.entities.CourseEntity;
import dev.rennan.courses.modules.courses.repositories.CourseRepository;

@Service
public class CreateCourseService {
    @Autowired
    private CourseRepository courseRepository;

    public CourseEntity execute(CourseEntity courseEntity) {
        this.courseRepository.findByName(courseEntity.getName())
                .ifPresent(course -> {
                    throw new CourseAlreadyExistsException();
                });

        return this.courseRepository.save(courseEntity);
    }
}
