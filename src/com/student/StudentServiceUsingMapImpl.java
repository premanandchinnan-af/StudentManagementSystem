package com.student;

import com.model.Student;

import java.util.Map;

public class StudentServiceUsingMapImpl implements StudentService {
    Map<Integer, Student> map = StudentRepository.getMap();

    @Override
    public void addStudentData(Student student) {
        //loadData();
        map.put(student.getStudentId(), student);
        System.out.println("Student id - " + student.getStudentId() + " Data added successfully");
    }

    @Override
    public void getAllStudentsData() {
        System.out.println("Size is : " + map.entrySet().size());
        for (Map.Entry<Integer, Student> entry : map.entrySet()) {
            System.out.println("Data from Map");
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }

    @Override
    public void updateStudentData(String phoneNumber, int id) {
        if (map.containsKey(id)) {
            Student student = map.get(id);
            student.setPhoneNumber(phoneNumber);
            map.put(id, student);
            System.out.println("Data updated successfully for id - " + id);
        } else {
            System.out.println("No data found for id - " + id);
        }
    }

    @Override
    public void getStudentDetail(int id) {
        if (map.containsKey(id)) {
            Student student = map.get(id);
            System.out.println("Data for id - " + id + " is : " + student);
        } else {
            System.out.println("No data found for id - " + id);
        }
    }

    @Override
    public void deleteStudentData(int id) {
        if (map.containsKey(id)) {
            map.remove(id);
            System.out.println("Data deleted successfully for id - " + id);
        } else {
            System.out.println("No data found for id - " + id);
        }
    }
}