package com.hibernate.service;

import com.hibernate.dto.CourseDTO;
import com.hibernate.dto.StudentDTO;
import com.hibernate.exception.CourseNotFoundException;
import com.hibernate.exception.StudentNotFoundException;

public interface StudentService {
    void saveStudent(StudentDTO studentDTO);

    StudentDTO findStudent(int studentId) throws StudentNotFoundException;

    void updateCourseDetails(int studentId, String courseName,int courseId) throws StudentNotFoundException;

    void deleteStudent(int studentId) throws StudentNotFoundException;

    StudentDTO findStudentWithCourse(int studentId) throws StudentNotFoundException;

    void addCourse(int studentId, CourseDTO courseDTO) throws StudentNotFoundException;

    void deleteCourse(int studentId, int courseId) throws StudentNotFoundException, CourseNotFoundException;
}
