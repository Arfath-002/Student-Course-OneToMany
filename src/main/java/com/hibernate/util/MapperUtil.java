package com.hibernate.util;

import com.hibernate.dto.CourseDTO;
import com.hibernate.dto.StudentDTO;
import com.hibernate.entity.Course;
import com.hibernate.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class MapperUtil {
    private MapperUtil() {

    }

    public static StudentDTO convertStudentEntityToDto(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setFirstName(student.getFirstName());
        studentDTO.setLastName(student.getLastName());
        studentDTO.setGender(student.getGender());
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobileNumber(student.getMobileNumber());
        studentDTO.setEmailId(student.getEmailId());
        List<CourseDTO> courseDTOList = student.getCourseList().stream()
                .map(MapperUtil::convertCourseEntityToDtoWithoutStudent)
                .collect(Collectors.toList());
        studentDTO.setCourseDTOList(courseDTOList);
        return studentDTO;
    }
    public static CourseDTO convertCourseEntityToDtoWithoutStudent(Course course) {
        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setCourseId(course.getCourseId());
        courseDTO.setCourseName(course.getCourseName());
        courseDTO.setCourseType(course.getCourseType());
        return courseDTO;
    }

    public static CourseDTO convertCourseEntityToDto(Course course){
        CourseDTO courseDTO=new CourseDTO();
        courseDTO.setCourseName(course.getCourseName());
        courseDTO.setCourseType(course.getCourseType());
        courseDTO.setStudentDTO(convertStudentEntityToDtoWithoutCourse(course.getStudent()));
        return courseDTO;
    }

    public static StudentDTO convertStudentEntityToDtoWithoutCourse(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setFirstName(student.getFirstName());
        studentDTO.setLastName(student.getLastName());
        studentDTO.setGender(student.getGender());
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobileNumber(student.getMobileNumber());
        studentDTO.setEmailId(student.getEmailId());
        return studentDTO;
    }
    public static Student convertStudentDtoToEntity(StudentDTO studentDTO) {
        Student student = new Student();
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setGender(studentDTO.getGender());
        student.setCity(studentDTO.getCity());
        student.setState(studentDTO.getState());
        student.setMobileNumber(studentDTO.getMobileNumber());
        student.setEmailId(studentDTO.getEmailId());
        List<Course> courseList = studentDTO.getCourseDTOList().stream().map(courseDTO -> {
            Course course = convertCourseDtoToEntity(courseDTO);
            course.setStudent(student);
            return course;
        }).toList();
        student.setCourseList(courseList);
        return student;
    }
    public static Course convertCourseDtoToEntity(CourseDTO courseDTO) {
        Course course = new Course();
        course.setCourseName(courseDTO.getCourseName());
        course.setCourseType(courseDTO.getCourseType());
        return course;
    }


}
