package com.student;

import com.model.Student;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StudentServiceUsingFileImpl implements StudentService {

    private final Map<Integer, Student> map = StudentRepository.getMap();

    private static boolean checkDeletion(Student removeStudent) {
        if (removeStudent == null) {
            System.out.println("Student not found");
            return false;
        }
        return true;
    }

    @Override
    public void addStudentData(Student student) {
        try {
            FileWriter fileWriter = new FileWriter("StudentDetails.txt");
            String studentData = "Student ID : " + student.getStudentId() + ", Name : " + student.getName() + ", Age : " + student.getAge() + ", Phone : " + student.getPhoneNumber() + ",Department : " + student.getDepartment() + ", Marks : " + student.getMarks() + ", Courses : " + student.getCourses();
            System.out.println(studentData);
            map.put(student.getStudentId(), student);
            writeFile(fileWriter, map);
            fileWriter.close();

        } catch (Exception e) {
            System.out.println("Error while writing to file: " + e.getMessage());
        }
    }

    private void writeFile(FileWriter fileWriter, Map<Integer, Student> map) throws IOException {
        for (Map.Entry<Integer, Student> entry : map.entrySet()) {
            System.out.println(entry);
            fileWriter.write(entry.getKey() + " - " + entry.getValue() + "\n");
        }
    }

    @Override
    public void deleteStudentData(int studentId) {
        Student removeStudent = map.remove(studentId);
        boolean value = checkDeletion(removeStudent);
        try {
            if (value) {
                FileWriter fileWriter = new FileWriter("StudentDetails.txt");
                writeFile(fileWriter, map);
                fileWriter.close();
            } else {
                System.out.println("Student with ID " + studentId + " not found. Deletion failed.");
            }
        } catch (Exception e) {
            System.out.println("Error while writing to file: " + e.getMessage());
        }
    }

    @Override
    public void updateStudentData(String Phone, int id) {
        Student student = map.get(id);
        if (student != null) {
            student.setPhoneNumber(Phone);
            map.put(id, student);
            try {
                FileWriter fileWriter = new FileWriter("StudentDetails.txt");
                writeFile(fileWriter, map);
                fileWriter.close();
            } catch (Exception e) {
                System.out.println("Error while writing to file: " + e.getMessage());
            }
        }
    }

    @Override
    public void getAllStudentsData() {
        List<String> studentList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("StudentDetails.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                studentList.add(line);
            }

        } catch (Exception e) {
            System.out.println("Error while reading from file: " + e.getMessage());
        }
        displayStudentDetails(studentList);
    }

    public void displayStudentDetails(List<String> studentList) {
        System.out.println("Student details from file:");
        for (String student : studentList) {
            System.out.println(student);
        }
    }

    @Override
    public void getStudentDetail(int studentId) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("StudentDetails.txt"));
            String line = "";
            while ((line = reader.readLine()) != null) {
                if (line.contains("Student ID : " + studentId)) {
                    System.out.println("Student details for ID " + studentId + " : " + line);
                }
            }
        } catch (Exception e) {
            System.out.println("Error while reading from file: " + e.getMessage());
        }
    }
}