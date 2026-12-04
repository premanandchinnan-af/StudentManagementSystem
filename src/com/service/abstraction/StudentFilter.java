package com.service.abstraction;

import com.model.Student;
import com.repository.StudentRepository;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public abstract class StudentFilter {

    private final Map<Integer, Student> map = StudentRepository.getMap();

    public static Set<String> getCourseList() {
        Set<String> courses = new HashSet<>();
        courses.add("JAVA");
        courses.add("PYTHON");
        courses.add("SPRING BOOT");
        courses.add("ANGULAR");
        courses.add("DATA SCIENCE");
        return courses;
    }

    public abstract void filterByCourse(String course);
}