package com.hibernate.main;

import com.hibernate.dto.CourseDTO;
import com.hibernate.dto.StudentDTO;
import com.hibernate.service.CourseService;
import com.hibernate.service.StudentService;
import com.hibernate.service.impl.CourseServiceImpl;
import com.hibernate.service.impl.StudentServiceImpl;
import com.hibernate.util.InputUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    static void main() {
        App app = new App();
        app.run();
    }

    public void run() {
        StudentService studentService = new StudentServiceImpl();
        CourseService courseService = new CourseServiceImpl();
        try (Scanner scanner = new Scanner(System.in)) {
            do {
                System.out.println("Welcome to Student-Course");
                int menuOption = InputUtil.acceptMenuOption(scanner);
                switch (menuOption) {
                    case 1:
                        StudentDTO studentDTO = InputUtil.acceptStudentDetailsToSave(scanner);
                        CourseDTO courseDTO = InputUtil.acceptCourseDetailsToSave(scanner);
                        List<CourseDTO> courseDTOList = new ArrayList<>();
                        courseDTOList.add(courseDTO);
                        studentDTO.setCourseDTOList(courseDTOList);
                        studentService.saveStudent(studentDTO);
                        System.out.println("Student has been saved successfully.");
                        break;
                    case 2:
                        int studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        studentDTO = studentService.findStudent(studentId);
                        System.out.println("Student has been fetched successfully.");
                        System.out.println(studentDTO);
                        studentDTO = studentService.findStudentWithCourse(studentId);
                        System.out.println("Student with course has been fetched successfully.");
                        System.out.println(studentDTO);
                        break;
                    case 3:
                        studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        int courseId = InputUtil.acceptCourseIdToOperate(scanner);
                        String courseName = InputUtil.acceptCourseDetailsToUpdate(scanner);
                        studentService.updateCourseDetails(studentId, courseName,courseId);
                        System.out.println("Course details of student have been updated successfully.");
                        break;
                    case 4:
                        studentId= InputUtil.acceptStudentIdToOperate(scanner);
                        studentService.deleteStudent(studentId);
                        System.out.println("Student has been deleted successfully.");
                        break;
                    case 5:
                        courseId = InputUtil.acceptCourseIdToOperate(scanner);
                        courseDTO = courseService.findCourse(courseId);
                        System.out.println("Course details has been fetched successfully.");
                        System.out.println(courseDTO);
                        courseDTO = courseService.findCourseWithStudent(courseId);
                        System.out.println("Course with Student has been fetched successfully.");
                        System.out.println(courseDTO);
                        break;
                    case 6:
                        studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        courseDTO = InputUtil.acceptCourseDetailsToSave(scanner);
                        studentService.addCourse(studentId, courseDTO);
                        System.out.println("Course has been added successfully.");
                        break;
                    case 7:
                        studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        courseId = InputUtil.acceptCourseIdToOperate(scanner);
                        studentService.deleteCourse(studentId, courseId);
                        System.out.println("Course has been deleted successfully.");
                        break;
                    default:
                        System.out.println("Invalid option entered.");


                }
            } while (InputUtil.wantToContinue(scanner));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
