package com.hibernate.repository.impl;

import com.hibernate.config.DatabaseConfig;
import com.hibernate.entity.Course;
import com.hibernate.entity.Student;
import com.hibernate.repository.StudentRepository;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;



public class StudentRepositoryImpl implements StudentRepository {
    private static final SessionFactory sessionFactory= DatabaseConfig.getSessionFactory();
    @Override
    public void saveStudent(Student student) {
        try(Session session=sessionFactory.openSession()){
            Transaction tx=session.beginTransaction();
            session.persist(student);
            tx.commit();
        }

    }

    @Override
    public Student findStudent(int studentId) {
        try(Session session=sessionFactory.openSession()){
            Student student=session.find(Student.class,studentId);
            return student;
        }
    }

    @Override
    public void updateCourseDetails(int studentId, String courseName, int courseId) {
        try(Session session=sessionFactory.openSession()){
            Transaction tx=session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            student.getCourseList()
                    .stream()
                    .filter(course->course.getCourseId()==courseId)
                    .findFirst()
                    .ifPresent(course -> course.setCourseName(courseName));

            session.merge(student);
            tx.commit();
        }
    }


    @Override
    public void deleteStudent(int studentId) {
        try(Session session=sessionFactory.openSession()){
            Transaction tx=session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            session.remove(student);
            tx.commit();
        }
    }

    @Override
    public Student findStudentWithCourse(int studentId) {
        try(Session session=sessionFactory.openSession()){
            Student student=session.find(Student.class,studentId);
            Hibernate.initialize(student.getCourseList());
            return student;

        }
    }

    @Override
    public void addCourse(int studentId, Course course) {
        try(Session session=sessionFactory.openSession()){
            Transaction tx=session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            Hibernate.initialize(student.getCourseList().add(course));
            //owner.getPetList().add(pet);
            session.persist(student);
            tx.commit();
        }
    }

    @Override
    public void deleteCourse(int studentId, int courseId) {
        try(Session session=sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student=session.find(Student.class,studentId);
            student.getCourseList().removeIf(course->course.getCourseId()==courseId);
            session.merge(student);
            tx.commit();
        }
    }


}
