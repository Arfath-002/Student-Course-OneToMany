package com.hibernate.dto;

import com.hibernate.enums.Gender;
import com.hibernate.enums.Grade;
import lombok.Data;

import java.util.List;

@Data
public class StudentDTO {
    private int id;
    private String firstName;
    private String lastName;
    private Gender gender;
    private String city;
    private String state;
    private String mobileNumber;
    private String emailId;
    private Grade grade;
    private List<CourseDTO> courseDTOList;


}
