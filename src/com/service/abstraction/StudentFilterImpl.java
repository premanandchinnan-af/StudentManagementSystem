package com.service.abstraction;

import com.model.Student;

import java.util.Map;
import java.util.Set;

public class StudentFilterImpl extends StudentFilter {

    private final Map<Integer, Student> studentMap;

    public StudentFilterImpl(Map<Integer, Student> studentMap) {
        this.studentMap = studentMap;
    }


    @Override
    public void filterByCourse(String course) {

        Set<String> courses = getCourseList();

        if (courses.contains(course.toUpperCase())) {
            for (Student student : studentMap.values()) {
                for (String selectedCourse : student.getCourses()) {
                    if (selectedCourse.equalsIgnoreCase(course)) {
                        System.out.println(student);
                    }
                }
            }
        } else {
            System.out.println("Course not found in the list.");
        }
    }
}