package com.hibernate.dto;

import com.hibernate.enums.CourseType;
import lombok.Data;

@Data
public class CourseDTO {
    private int courseId;
    private String courseName;
    private CourseType courseType;
    private StudentDTO studentDTO;


}
