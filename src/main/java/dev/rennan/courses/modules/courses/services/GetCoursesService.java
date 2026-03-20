package dev.rennan.courses.modules.courses.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dev.rennan.courses.modules.courses.dto.CourseResponseDTO;
import dev.rennan.courses.modules.courses.entities.CourseEntity;
import dev.rennan.courses.modules.courses.repositories.CourseRepository;

@Service
public class GetCoursesService {

    @Autowired
    private CourseRepository courseRepository;

    private List<CourseEntity> findCourse(String name, String category) {
        if (name == null && category == null) {
            return this.courseRepository.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(name,
                    category);
        }

        if (name != null) {
            return this.courseRepository.findByNameContainingIgnoreCase(name);
        }

        if (category != null) {
            return this.courseRepository.findByCategoryContainingIgnoreCase(category);
        }

        return this.courseRepository.findAll();
    }

    private CourseResponseDTO convertToDTO(CourseEntity courseEntity) {
        return new CourseResponseDTO(
                courseEntity.getId(),
                courseEntity.getName(),
                courseEntity.getCategory());
    }

    public List<CourseResponseDTO> execute(String name, String category) {

        List<CourseEntity> courses = this.findCourse(name, category);

        return courses.stream()
                .map(this::convertToDTO)
                .toList();
    }

}
