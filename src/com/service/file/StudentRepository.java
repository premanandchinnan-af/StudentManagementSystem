package com.service.file;

import com.model.Student;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public abstract class StudentRepository {

    public abstract void saveStudentDetails(Student student);

    public abstract void getStudentsDetailsFromFile();

    public abstract String getStudentDetailsById(int id);

    public void loadData() throws IOException {
        FileWriter fileWriter = new FileWriter("StudentDetails.txt");

        String student1 = "Student ID : 102, Name : Priya, Age : 21, Phone : 9876543210, Department : IT, Marks : 88.75, Courses : [Python, Data science]\n";

        String student2 = "Student ID : 103, Name : Karthik, Age : 23, Phone : 9123456789, Department : ECE, Marks : 92.50, Courses : [Python,AWS]\n";

        String student3 = "Student ID : 104, Name : Divya, Age : 20, Phone : 9012345678, Department : CSE, Marks : 85.25, Courses : [Java,SpringBoot]\n";

        String student4 = "Student ID : 105, Name : Arjun, Age : 22, Phone : 9345678901, Department : EEE, Marks : 78.90, Courses : [Angular,GCP]\n";

        fileWriter.write(student1);
        fileWriter.write(student2);
        fileWriter.write(student3);
        fileWriter.write(student4);

        fileWriter.close();

    }


}
