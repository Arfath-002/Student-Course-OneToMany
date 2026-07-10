package com.hibernate.entity;

import com.hibernate.enums.CourseType;
import jakarta.persistence.*;
import lombok.Data;



@Data
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int courseId;

    @Column(name="course_name",nullable = false)
    private String courseName;

    @Enumerated(value = EnumType.STRING)
    @Column(name="course_type",nullable = false)
    private CourseType courseType;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="student_id",referencedColumnName = "id",nullable = false)
    private Student student;
}
