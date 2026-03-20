package dev.rennan.courses.modules.courses.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class CourseErrorResponseDTO {
    private Integer status;
    private String message;

}
