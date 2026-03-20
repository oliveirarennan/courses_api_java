package dev.rennan.courses.exceptions;

public class CourseAlreadyExistsException extends RuntimeException {

    public CourseAlreadyExistsException() {
        super("Course already exists");
    }

}
