package com.hibernate.repository.impl;

import com.hibernate.config.DatabaseConfig;
import com.hibernate.entity.Course;
import com.hibernate.repository.CourseRepository;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class CourseReposiroyImpl implements CourseRepository {
    private static final SessionFactory sessionFactory= DatabaseConfig.getSessionFactory();    @Override
    public Course findCourse(int courseID) {
        try(Session session=sessionFactory.openSession()){
            Course course=session.find(Course.class,courseID);
            return course;
        }
    }

    @Override
    public Course findCourseWithStudent(int courseID) {
        try(Session session=sessionFactory.openSession()) {
            Course course = session.find(Course.class, courseID);
            Hibernate.initialize(course.getStudent());
            return course;
        }
    }
}
