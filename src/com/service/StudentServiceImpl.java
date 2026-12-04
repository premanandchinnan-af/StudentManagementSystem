/*
package com.service;

import com.model.Student;
import com.student.StudentService;
import com.student.StudentServiceImplementation;
import com.service.file.StudentRepository;
import com.service.file.StudentFileRepository;

public class StudentServiceImpl extends StudentAbstract implements StudentService {


    StudentRepository studentRepository = new StudentFileRepository();
    @Override
    public void addStudentData(Student student) {
        if (student.getName() == null || student.getName().isEmpty()) {
            System.out.println("Student name cannot be empty");
            return;
        }
        if (student.getStudentId() <= 0) {
            System.out.println( "Student id cannot be empty");
            return;
        }
        if (student.getPhoneNumber().length() != 10) {
            System.out.println("Phone number is invalid");
            return ;
        }
        if (student.getAge() < 18) {
            System.out.println("Student age cannot be less than 18");
            return ;
        }
        // call the method to load data in text file

        StudentServiceImplementation studentServiceImplementation = new StudentServiceImplementation();
        studentServiceImplementation.addStudentData(student);

        //studentRepository.saveStudentDetails(student);

        System.out.println("Student " + student.getName() + " with Student id - "
                + student.getStudentId() + " successfully added, Welcome to our portal");
    }

    @Override
    public void deleteStudentData(int studentId) {
        StudentServiceImplementation.deleteStudentData(studentId);

        */
/*List<String> student = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader("StudentDetails.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                if(! line.contains("Student ID : " + studentId)){
                    student.add(line);
                }
            }
            br.close();

            FileWriter writer = new FileWriter("StudentDetails.txt");
            for(String str: student){
                writer.write(str + System.lineSeparator());
            }
            writer.close();
            System.out.println("Successfully deleted student details with Student id - " + studentId);

        }catch (Exception e){
            System.out.println("Error while deleting student details - " + e.getMessage());
        }*//*


    }

    @Override
    public void updateStudentData(String phoneNumber, int id) {
        StudentServiceImplementation.updateStudentData(phoneNumber,id);
        getStudentDetail(id);




        */
/*StudentService studentService = new StudentServiceImpl();
        StudentRepository studentRepository = new StudentFileRepository();
        String existingStudentDetail = studentService.viewStudentDetails(id);
        String updateDetail = existingStudentDetail.replaceAll(
                "Phone\\s*:\\s*\\d+",
                "Phone : " + phoneNumber);

       try{
           FileWriter writer = new FileWriter("StudentDetails.txt");
           studentRepository.loadData();
           writer.write(updateDetail + System.lineSeparator());

           writer.close();

       }catch (Exception e){
           System.out.println("Error while updating student details - " + e.getMessage());
       }*//*


      //  System.out.println("Updated student details: " + updateDetail);
    }

    @Override
    public void getAllStudentsData() {
        System.out.println("Existing students details ");
        StudentServiceImplementation.getAllStudentsData();

        // retrieve from map
        //studentRepository.getStudentsDetailsFromFile();
    }

    @Override
    public void getStudentDetail(int studentId) {
      //  System.out.print("Existing students details - ");
        StudentServiceImplementation.getStudentDetail(studentId);

    }
}
*/
