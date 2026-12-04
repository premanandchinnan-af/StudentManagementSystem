package com.model;

import java.util.List;
import java.util.Set;

public class Student {

    private String name;
    private int age;
    private int studentId;
    private Set<String> courses;
    private String phoneNumber;
    private String department;
    private double marks;

    public Student(String name, int age, int studentId, Set<String> courses, String phoneNumber, String department, double marks) {
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.courses = courses;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.marks = marks;
    }

    public Student() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public Set<String> getCourses() {
        return courses;
    }

    public void setCourses(Set<String> courses) {
        this.courses = courses;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student ID : " + studentId +
                ", Name : " + name +
                ", Age : " + age +
                ", Phone : " + phoneNumber +
                ", Department : " + department +
                ", Marks : " + marks +
                ", Courses : " + courses;
    }
}
