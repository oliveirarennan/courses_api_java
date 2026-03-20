package dev.rennan.courses.modules.courses.controllers;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import dev.rennan.courses.modules.courses.dto.CourseErrorResponseDTO;
import dev.rennan.courses.modules.courses.dto.UpdateCourseRequestDTO;
import dev.rennan.courses.modules.courses.entities.CourseEntity;
import dev.rennan.courses.modules.courses.services.ActivateCourseService;
import dev.rennan.courses.modules.courses.services.CreateCourseService;
import dev.rennan.courses.modules.courses.services.DeleteCourseService;
import dev.rennan.courses.modules.courses.services.GetCoursesService;
import dev.rennan.courses.modules.courses.services.UpdateCourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private CreateCourseService createCourseService;

    @Autowired
    private GetCoursesService getCoursesService;

    @Autowired
    private UpdateCourseService updateCourseService;

    @Autowired
    private ActivateCourseService activateCourseService;

    @Autowired
    private DeleteCourseService deleteCourseService;

    @PostMapping("/")
    public ResponseEntity<Object> create(@Valid @RequestBody CourseEntity courseEntity, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            Map<String, String> validationErrors = new HashMap<>();

            bindingResult.getFieldErrors()
                    .forEach(error -> validationErrors.put(error.getField(), error.getDefaultMessage()));

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(validationErrors);
        }

        try {

            var result = this.createCourseService.execute(courseEntity);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (Exception e) {
            var errorResponse = new CourseErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    @GetMapping("/")
    public ResponseEntity<Object> searchCourses(@RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "category", required = false) String category) {

        try {
            var result = this.getCoursesService.execute(name, category);

            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", HttpStatus.BAD_REQUEST.value(),
                    "message", e.getMessage()));
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateCourse(@PathVariable String id,
            @RequestBody UpdateCourseRequestDTO updateCourseRequestDTO) {

        try {
            var result = this.updateCourseService.execute(UUID.fromString(id), updateCourseRequestDTO);
            return ResponseEntity.ok().body(result);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", HttpStatus.BAD_REQUEST.value(),
                    "message", e.getMessage()));
        }
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<Object> updateCourse(@PathVariable String id) {

        try {
            var result = this.activateCourseService.execute(UUID.fromString(id));
            return ResponseEntity.ok().body(result);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", HttpStatus.BAD_REQUEST.value(),
                    "message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteCourse(@PathVariable String id) {
        try {
            this.deleteCourseService.execute(UUID.fromString(id));
            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", HttpStatus.BAD_REQUEST.value(),
                    "message", e.getMessage()));
        }
    }

}
