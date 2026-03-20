package dev.rennan.courses.modules.courses.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.rennan.courses.exceptions.CourseNotFoundException;
import dev.rennan.courses.modules.courses.repositories.CourseRepository;

@Service
public class DeleteCourseService {
    @Autowired
    CourseRepository courseRepository;

    public void execute(UUID id) {
        var course = this.courseRepository.findById(id).orElseThrow(() -> new CourseNotFoundException());
        this.courseRepository.delete(course);
    }
}
