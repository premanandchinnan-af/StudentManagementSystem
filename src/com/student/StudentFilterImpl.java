package com.student;

import com.model.Student;

import java.util.Map;

public class StudentFilterImpl extends StudentFilter {

    private Map<Integer, Student> studentMap;

    public StudentFilterImpl(Map<Integer,Student> studentMap) {
        this.studentMap = studentMap;
    }


    @Override
    public void filterByCourse(String course) {

        boolean found = false;
        for(Student student : studentMap.values()){
            for(String selectedCourse : student.getCourses()){
                if(selectedCourse.equalsIgnoreCase(course)){
                    System.out.println(student);
                    found = true;
                }
            }

        }
    }
}
