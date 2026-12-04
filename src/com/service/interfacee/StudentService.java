package com.service.interfacee;

import com.model.Student;

public interface StudentService {

    void addStudentData(Student student);

    void deleteStudentData(int studentId);

    void updateStudentData(String Phone, int id);

    void getAllStudentsData();

    void getStudentDetail(int studentId);

}