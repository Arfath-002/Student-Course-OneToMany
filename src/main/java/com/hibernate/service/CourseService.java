package com.hibernate.service;

import com.hibernate.dto.CourseDTO;
import com.hibernate.entity.Course;
import com.hibernate.exception.CourseNotFoundException;

public interface CourseService {
    CourseDTO findCourse(int courseID) throws CourseNotFoundException;

    CourseDTO findCourseWithStudent(int courseID) throws CourseNotFoundException;

}
