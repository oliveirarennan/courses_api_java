package dev.rennan.courses.modules.courses.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.rennan.courses.exceptions.CourseNotFoundException;
import dev.rennan.courses.modules.courses.dto.CourseResponseDTO;
import dev.rennan.courses.modules.courses.dto.UpdateCourseRequestDTO;
import dev.rennan.courses.modules.courses.repositories.CourseRepository;

@Service
public class UpdateCourseService {

    @Autowired
    private CourseRepository courseRepository;

    public CourseResponseDTO execute(UUID id, UpdateCourseRequestDTO updateCourseRequestDTO) {
        var course = this.courseRepository.findById(id).orElseThrow(
                () -> new CourseNotFoundException());

        if (updateCourseRequestDTO.getName() != null && !updateCourseRequestDTO.getName().isBlank()) {
            course.setName(updateCourseRequestDTO.getName());
        }

        if (updateCourseRequestDTO.getCategory() != null && !updateCourseRequestDTO.getCategory().isBlank()) {
            course.setCategory(updateCourseRequestDTO.getCategory());
        }

        var updatedCourse = this.courseRepository.save(course);

        return CourseResponseDTO.builder().id(updatedCourse.getId()).name(updatedCourse.getName())
                .category(updatedCourse.getCategory()).build();

    }
}
