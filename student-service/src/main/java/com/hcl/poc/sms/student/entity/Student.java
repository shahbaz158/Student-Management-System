package com.hcl.poc.sms.student.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "roll_number", unique = true, nullable = false)
    private int rollNumber;

    @Column(name = "student_class", nullable = false)
    private int studentClass;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(Long id, String name, int rollNumber, int studentClass) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
        this.studentClass = studentClass;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public int getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(int studentClass) {
        this.studentClass = studentClass;
    }

    // toString() method
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rollNumber='" + rollNumber + '\'' +
                ", studentClass='" + studentClass + '\'' +
                '}';
    }
}
