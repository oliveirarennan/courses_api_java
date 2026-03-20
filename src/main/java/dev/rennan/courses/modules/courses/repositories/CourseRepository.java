package dev.rennan.courses.modules.courses.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.rennan.courses.modules.courses.entities.CourseEntity;

public interface CourseRepository extends JpaRepository<CourseEntity, UUID> {
    Optional<CourseEntity> findById(UUID id);

    Optional<CourseEntity> findByName(String name);

    List<CourseEntity> findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(String name,
            String category);

    List<CourseEntity> findByNameContainingIgnoreCase(String name);

    List<CourseEntity> findByCategoryContainingIgnoreCase(String category);

}
