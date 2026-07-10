package com.hibernate.repository;

import com.hibernate.entity.Course;

public interface CourseRepository {
    Course findCourse(int courseID);

    Course findCourseWithStudent(int courseID);

}
