package com.hibernate.repository;

import com.hibernate.dto.CourseDTO;
import com.hibernate.dto.StudentDTO;
import com.hibernate.entity.Course;
import com.hibernate.entity.Student;
import com.hibernate.exception.CourseNotFoundException;
import com.hibernate.exception.StudentNotFoundException;

public interface StudentRepository {
    void saveStudent(Student student);

    Student findStudent(int studentId) ;

    void updateCourseDetails(int studentId, String courseName,int courseId) ;



    void deleteStudent(int studentId) ;

    Student findStudentWithCourse(int studentId) ;

    void addCourse(int studentId, Course course) ;

    void deleteCourse(int studentId, int courseId) ;
}
