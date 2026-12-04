package com.repository;

import com.model.Student;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class StudentRepository {

    private static Map<Integer, Student> map = new HashMap<>();

    public static Map<Integer, Student> getMap() {
        return map;
    }

    public void loadData() {

        map.put(101, new Student("Priya", 21, 101, new HashSet<>( Arrays.asList("Python", "Data science")), "8989898909", "MECH", 88.75));
        map.put(102, new Student("Karthik", 23, 102, new HashSet<>(Arrays.asList("Python", "Angular")), "9123456789", "ECE", 92.50));
        map.put(103, new Student("Divya", 20, 103, new HashSet<>(Arrays.asList("Java", "SpringBoot")), "9012345678", "CSE", 85.25));
        map.put(104, new Student("Arjun", 22, 104, new HashSet<>(Arrays.asList("Angular", "Java")), "9345678901", "EEE", 78.90));

        writeInFile();
    }

    private void writeInFile() {
        try {
            FileWriter fileWriter = new FileWriter("StudentDetails.txt");
            for (Map.Entry<Integer, Student> entyr : map.entrySet()) {
                fileWriter.write(entyr.getKey() + " - " + entyr.getValue() + "\n");
            }

            fileWriter.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}