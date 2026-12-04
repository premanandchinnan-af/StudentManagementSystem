package com.student;

import java.util.HashSet;
import java.util.Set;

public abstract class StudentFilter {

    public abstract void filterByCourse(String course);

    public static Set<String> getCourseList() {
        Set<String> courses = new HashSet<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("SpringBoot");
        courses.add("Angular");
        courses.add("Data Science");
        return courses;
    }
}
