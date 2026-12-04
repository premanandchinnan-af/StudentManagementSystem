import com.model.Student;
import com.student.*;

import java.io.IOException;
import java.util.Scanner;
import java.util.Set;

public class StudentManagementSystem {

    public static void main(String[] args) throws IOException {

        StudentRepository dataLoading = new StudentRepository();
        dataLoading.loadData();

        System.out.println("Welcome to Student Management System");

        System.out.println("Enter 1 to add student details");
        System.out.println("Enter 2 to view all existing student details");
        System.out.println("Enter 3 to update student details");
        System.out.println("Enter 4 to delete student details");
        System.out.println("Enter 5 to exit the application");
        System.out.println("Enter 6 to view the list of courses");
        System.out.println("Only Admin can filter the students based on the course name - 7");

        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();
        if (value >= 1 && value <= 5) {
            StudentService service = selectImplementationType(sc);
            if (service == null) return;
            studentOperation(value, sc, service);
            sc.close();
        } else if (value == 6) {
            System.out.println(StudentFilter.getCourseList());
            sc.close();
        } else if (value == 7) {
            StudentFilter filter = new StudentFilterImpl(StudentRepository.getMap());
            System.out.print("Enter the course name to filter the students: ");
            filter.filterByCourse(sc.next());
            sc.close();
        } else {
            System.out.println("Exiting the application");
            sc.close();
            return;
        }
        sc.close();
    }

    private static StudentService selectImplementationType(Scanner sc) {
        System.out.println("Select Storage Type");
        System.out.println("1. Map");
        System.out.println("2. File");

        int storageType = sc.nextInt();

        StudentService service = null;

        if (storageType == 1) {
            service = new StudentServiceUsingMapImpl();
        } else if (storageType == 2) {
            service = new StudentServiceUsingFileImpl();
        } else {
            System.out.println("Invalid Storage Type");
            return null;
        }
        return service;
    }

    private static void studentOperation(int value, Scanner sc, StudentService service) {
        switch (value) {
            case 1:
                addStudent(sc, service);
                break;
            case 2:
                viewStudentDetails(service);
                break;
            case 3:
                updateStudent(sc, service);
                break;
            case 4:
                deleteStudentDetails(sc, service);
                break;
            case 5:
                System.out.print("Enter the student id to view the details : ");
                int id = sc.nextInt();
                viewStudentDetails(id, service);
                break;
            default:
                System.out.println("Invalid input");

        }
    }

    private static void courseList() {

        System.out.println(StudentFilter.getCourseList());
    }

    private static void updateStudent(Scanner sc, StudentService service) {
        System.out.println("Only phone number can be updated. Enter 'yes' to update phone number or 'no' to cancel");
        String phoneUpdateConfirmation = sc.next();
        if (phoneUpdateConfirmation.equals("yes")) {
            System.out.print("Enter new phone number: ");
            String newPhoneNumber = sc.next();
            updateStudentDetails(newPhoneNumber, sc, service);
        } else if (phoneUpdateConfirmation.equals("no")) {
            System.out.println("Phone number update cancelled");
        } else {
            System.out.println("Invalid input");
        }
    }

    private static void viewStudentDetails(StudentService service) {
        service.getAllStudentsData();
    }

    private static void viewStudentDetails(int id, StudentService service) {
        service.getStudentDetail(id);
    }

    private static void addStudent(Scanner sc, StudentService service) {
        System.out.print("Enter your name: ");
        String name = sc.next();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.print("Enter your student ID: ");
        int studentId = sc.nextInt();
        System.out.println("Available courses: " + String.join(", ", StudentFilter.getCourseList()));
        System.out.print("Select your courses from above list and enter with comma separated: ");
        Set<String> courses = Set.of(sc.next().split(","));
        System.out.print("Enter your phone number: ");
        String number = sc.next();
        System.out.print("Enter your department: ");
        String department = sc.next();
        System.out.print("Enter your marks: ");
        double marks = sc.nextDouble();

        Student student = new Student(name, age, studentId, courses, number, department, marks);
        service.addStudentData(student);
    }

    private static void updateStudentDetails(String phoneNumber, Scanner sc, StudentService service) {
        System.out.print("Enter your student id: ");
        int id = sc.nextInt();
        service.getAllStudentsData();
    }

    private static void deleteStudentDetails(Scanner sc, StudentService service) {
        System.out.print("Enter the student id to delete the details: ");
        int id = sc.nextInt();
        service.deleteStudentData(id);

        System.out.println("After deletion of Student id " + id);
        viewStudentDetails(service);
    }
}