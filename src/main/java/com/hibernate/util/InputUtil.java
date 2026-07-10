package com.hibernate.util;

import com.hibernate.dto.CourseDTO;
import com.hibernate.dto.StudentDTO;
import com.hibernate.enums.CourseType;
import com.hibernate.enums.Gender;
import com.hibernate.enums.Grade;

import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {
    private InputUtil() {

    }

    public static int acceptMenuOption(Scanner scanner) {
        System.out.println("Enter 1 to save:");
        System.out.println("Enter 2 to fetch student details:");
        System.out.println("Enter 3 to update course name:");
        System.out.println("Enter 4 to delete student:");
        System.out.println("Enter 5 to fetch course details");
        System.out.println("Press 6 to add new Course.");
        System.out.println("Press 7 to delete Course details.");
        int menuOption = scanner.nextInt();
        if (menuOption == 1 || menuOption == 2 || menuOption == 3 || menuOption == 4 || menuOption == 5 || menuOption == 6 || menuOption == 7) {
            return menuOption;
        } else {
            return acceptMenuOption(scanner);
        }
    }

    public static StudentDTO acceptStudentDetailsToSave(Scanner scanner) {
        System.out.println("Enter first name of student:");
        String firstName = scanner.next();
        System.out.println("Enter last name of student:");
        String lastName = scanner.next();
        System.out.println("Enter gender of owner:" + Arrays.asList(Gender.values()).toString());
        String gender = scanner.next().toUpperCase();
        System.out.println("Enter city of owner:");
        String city = scanner.next();
        System.out.println("Enter state of owner:");
        String state = scanner.next();
        System.out.println("Enter mobile number of owner:");
        String mobileNumber = scanner.next();
        System.out.println("Enter email id of owner:");
        String emailId = scanner.next();
        System.out.println("Enter Grade");
        String grade=scanner.next();
        try {
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setFirstName(firstName);
            studentDTO.setLastName(lastName);
            studentDTO.setGender(Gender.valueOf(gender));
            studentDTO.setCity(city);
            studentDTO.setState(state);
            studentDTO.setMobileNumber(mobileNumber);
            studentDTO.setEmailId(emailId);
            studentDTO.setGrade(Grade.valueOf(grade));
            return studentDTO;
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
            return acceptStudentDetailsToSave(scanner);
        }
    }

    public static CourseDTO acceptCourseDetailsToSave(Scanner scanner) {
        System.out.println("enter course name:");
        String courseName = scanner.next();
        System.out.println("enter course type" + Arrays.asList(CourseType.values()).toString());
        String courseType = scanner.next().toUpperCase();
        try {
            CourseDTO courseDTO = new CourseDTO();
            courseDTO.setCourseName(courseName);
            courseDTO.setCourseType(CourseType.valueOf(courseType));
            return courseDTO;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return acceptCourseDetailsToSave(scanner);
        }

    }
    public static boolean wantToContinue(Scanner scanner) {
        System.out.println("Press Y to continue and N to exit.");
        char choice = scanner.next().toUpperCase().charAt(0);
        return 'Y' == choice;
    }

    public static String acceptCourseDetailsToUpdate(Scanner scanner) {
        System.out.println("Enter updated name of course:");
        return scanner.next();
    }

    public static int acceptStudentIdToOperate(Scanner scanner) {
        System.out.println("Enter id of student:");
        return scanner.nextInt();
    }

    public static int acceptCourseIdToOperate(Scanner scanner) {
        System.out.println("Enter id of course:");
        return scanner.nextInt();
    }
}


