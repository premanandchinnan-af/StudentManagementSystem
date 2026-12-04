package com.service.file;

import com.model.Student;
import com.student.StudentServiceUsingMapImpl;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentFileRepository extends StudentRepository {

    static Map<Integer, Student> studentDetails = new HashMap<>();

    public void saveStudentDetails(Student student) {

        studentDetails.put(student.getStudentId(), student);
        try {
            FileWriter fileWriter = new FileWriter("StudentDetails.txt");
            String studentData = "Student ID : " + student.getStudentId() +
                    ", Name : " + student.getName() +
                    ", Age : " + student.getAge() +
                    ", Phone : " + student.getPhoneNumber() +
                    ",Department : " + student.getDepartment() +
                    ", Marks : " + student.getMarks() +
                    ", Courses : " + student.getCourses();
            System.out.println(studentData);
            fileWriter.write(studentData);
            fileWriter.close();

        }catch (Exception e){
            System.out.println("Error while writing to file: " + e.getMessage());
        }
    }

    public void getStudentsDetailsFromFile() {
        List<String> studentList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("StudentDetails.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                studentList.add(line);
            }

        }catch (Exception e){
            System.out.println("Error while reading from file: " + e.getMessage());
        }
        //
        StudentServiceUsingMapImpl studentServiceUsingMapImpl = new StudentServiceUsingMapImpl();
        studentServiceUsingMapImpl.getAllStudentsData();
      //  displayStudentDetails(studentList);
    }

    public void displayStudentDetails(List<String> studentList) {
        System.out.println("Student details from file:");
        for (String student : studentList) {
            System.out.println(student);
        }
    }

    public String getStudentDetailsById(int studentId){
        try{
            BufferedReader reader = new BufferedReader(new FileReader("StudentDetails.txt"));
            String line = "";
            while((line = reader.readLine()) != null){
                if(line.contains("Student ID : "+studentId)){
                    System.out.println("Student details for ID "+studentId+" : "+line);
                    return line;
                }
            }

        }catch(Exception e){
            System.out.println("Error while reading from file: " + e.getMessage());
        }

        return "";
    }
}
