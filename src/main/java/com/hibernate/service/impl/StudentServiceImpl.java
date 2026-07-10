package com.hibernate.service.impl;

import com.hibernate.dto.CourseDTO;
import com.hibernate.dto.StudentDTO;
import com.hibernate.entity.Course;
import com.hibernate.entity.Student;
import com.hibernate.exception.CourseNotFoundException;
import com.hibernate.exception.StudentNotFoundException;
import com.hibernate.repository.StudentRepository;
import com.hibernate.repository.impl.StudentRepositoryImpl;
import com.hibernate.service.StudentService;
import com.hibernate.util.MapperUtil;

import java.util.Objects;

public class StudentServiceImpl implements StudentService {
    private static StudentRepository studentRepository;
    private static final String STUDENT_NOT_FOUND="student.not.found";
    private static final String COURSE_NOT_FOUND="course.not.found";

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        Student student = MapperUtil.convertStudentDtoToEntity(studentDTO);
        studentRepository.saveStudent(student);
    }

    @Override
    public StudentDTO findStudent(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException(String.format(STUDENT_NOT_FOUND,studentId));
        }
        return MapperUtil.convertStudentEntityToDtoWithoutCourse(student);
    }

    @Override
    public void updateCourseDetails(int studentId, String courseName,int courseId) throws StudentNotFoundException {
        Student student = studentRepository.findStudentWithCourse(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException(String.format(STUDENT_NOT_FOUND,studentId));
        }else if(Objects.isNull(student.getCourseList().stream().filter(course->courseId==course.getCourseId()).findFirst().isEmpty())) {
            throw new CourseNotFoundException(String.format(COURSE_NOT_FOUND, courseId));
        }else {
            studentRepository.updateCourseDetails(studentId,courseName, courseId);
        }

    }

    @Override
    public void deleteStudent(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException(String.format(STUDENT_NOT_FOUND,studentId));
        }
        studentRepository.deleteStudent(studentId);
    }

    @Override
    public StudentDTO findStudentWithCourse(int studentId) throws StudentNotFoundException {
        Student student = studentRepository.findStudentWithCourse(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException(String.format(STUDENT_NOT_FOUND,studentId));
        }
        return MapperUtil.convertStudentEntityToDto(student);
    }

    @Override
    public void addCourse(int studentId, CourseDTO courseDTO) throws StudentNotFoundException {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException(String.format(STUDENT_NOT_FOUND,studentId));
        }
        Course course=MapperUtil.convertCourseDtoToEntity(courseDTO);
course.setStudent(student);
studentRepository.addCourse(studentId,course);
    }

    @Override
    public void deleteCourse(int studentId, int courseId) throws StudentNotFoundException, CourseNotFoundException {
        Student student = studentRepository.findStudentWithCourse(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student Not Found");
        }else if(Objects.isNull(student.getCourseList().stream().filter(course->courseId==course.getCourseId()).findFirst().isEmpty())) {
            throw new CourseNotFoundException(String.format(COURSE_NOT_FOUND, courseId));
        }else {
            studentRepository.deleteCourse(studentId, courseId);
        }
    }


}
