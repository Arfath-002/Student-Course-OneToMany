package com.hibernate.entity;
import com.hibernate.enums.Gender;
import com.hibernate.enums.Grade;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Data
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private int id;

    @Column(name="first_name",nullable = false)
    private String firstName;

    @Column(name="last_name",nullable = false)
    private String lastName;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    @Column(name="mobile_number",nullable = false,unique = true,length = 10)
    private String mobileNumber;

    @Column(name="email_id",nullable = false,unique = true)
    private String emailId;

    @Enumerated(value =EnumType.STRING)
    private Grade grade;


    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY,mappedBy = "student")
    private List<Course> courseList= new ArrayList<>();
}
