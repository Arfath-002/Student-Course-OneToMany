package com.hibernate.service.impl;

import com.hibernate.dto.CourseDTO;
import com.hibernate.entity.Course;
import com.hibernate.exception.CourseNotFoundException;
import com.hibernate.repository.CourseRepository;
import com.hibernate.repository.impl.CourseReposiroyImpl;
import com.hibernate.service.CourseService;
import com.hibernate.util.MapperUtil;

import java.util.Objects;

public class CourseServiceImpl implements CourseService {
    public static CourseRepository courseRepository;

    public CourseServiceImpl() {
        this.courseRepository = new CourseReposiroyImpl();
    }

    @Override
    public CourseDTO findCourse(int courseID) throws CourseNotFoundException {
        Course course=courseRepository.findCourse(courseID);
        if(Objects.isNull(course)){
            throw new CourseNotFoundException("course not found");
        }
        return MapperUtil.convertCourseEntityToDtoWithoutStudent(course);
    }

    @Override
    public CourseDTO findCourseWithStudent(int courseID) throws CourseNotFoundException {
        Course course=courseRepository.findCourseWithStudent(courseID);
        if(Objects.isNull(course)){
            throw new CourseNotFoundException("course not found");
        }
        return MapperUtil.convertCourseEntityToDto(course);
    }
}
