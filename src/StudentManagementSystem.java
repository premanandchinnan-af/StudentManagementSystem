import com.model.Student;
import com.repository.StudentRepository;
import com.service.abstraction.StudentFilter;
import com.service.abstraction.StudentFilterImpl;
import com.service.interfacee.StudentService;
import com.service.interfacee.StudentServiceUsingFileImpl;
import com.service.interfacee.StudentServiceUsingMapImpl;

import java.io.IOException;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class StudentManagementSystem {

    public static void main(String[] args) throws IOException {

        StudentRepository dataLoading = new StudentRepository();
        dataLoading.loadData();
        Scanner sc = new Scanner(System.in);
        char choice = 0;
        do {
            System.out.println("\nWelcome to Student Management System");
            System.out.println("Enter 1 to add student details");
            System.out.println("Enter 2 to view all existing student details");
            System.out.println("Enter 3 to update student details");
            System.out.println("Enter 4 to delete student details");
            System.out.println("Enter 5 to view student details based on student id");
            System.out.println("Enter 6 to view the list of courses");
            System.out.println("Only Admin can filter the students based on the course name - 7");
            System.out.println("Enter 8 to exit the application");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid numeric value.");
                sc.next();
                choice = 'Y';
                continue;
            }

            int value = sc.nextInt();
            if (value >= 1 && value <= 5) {
                StudentService service = selectImplementationType(sc);
                if (service == null) {
                    System.out.println("Invalid Implementation type selected");
                    continue;
                }
                studentOperation(value, sc, service);
            } else if (value == 6) {
                System.out.println(StudentFilter.getCourseList());
            } else if (value == 7) {
                StudentFilter filter = new StudentFilterImpl(StudentRepository.getMap());
                System.out.print("Enter the course name to filter the students: ");
                filter.filterByCourse(sc.next());
            } else if (value == 8) {
                System.out.println("Exiting the application");
            } else {
                System.out.println("Please enter a value from 1 to 8.");
                choice = 'Y';
                continue;
            }
            System.out.print("\nDo you want to continue (Y/N)? ");
            choice = sc.next().charAt(0);
            System.out.println("\n--------------------------------");
        } while (choice == 'Y' || choice == 'y');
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

    private static void addStudent(Scanner sc, StudentService service) {
        System.out.print("Enter your student ID: ");
        int studentId = sc.nextInt();
        if (isStudentIdExists(studentId)) {
            System.out.println("Student id " + studentId + " already exists. Please enter a unique student id.");
            return;
        }
        System.out.print("Enter your name: ");
        String name = sc.next();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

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

    private static void updateStudent(Scanner sc, StudentService service) {
        System.out.print("Enter the student id to update the details: ");
        int id = sc.nextInt();
        boolean studentExists = isStudentIdExists(id);
        if (!studentExists) {
            System.out.println("Student id " + id + " not found");
            return;
        }
        System.out.println("Only phone number can be updated. Enter 'yes' to update phone number or 'no' to cancel");
        String phoneUpdateConfirmation = sc.next();
        if (phoneUpdateConfirmation.equals("yes")) {
            System.out.print("Enter new phone number: ");
            String newPhoneNumber = sc.next();
            service.updateStudentData(newPhoneNumber, id);
        } else if (phoneUpdateConfirmation.equals("no")) {
            System.out.println("Phone number update cancelled");
        } else {
            System.out.println("Invalid input");
        }
    }

    private static void deleteStudentDetails(Scanner sc, StudentService service) {
        System.out.print("Enter the student id to delete the details: ");
        int id = sc.nextInt();
        boolean isStudentExists = isStudentIdExists(id);
        if (isStudentExists) {
            service.deleteStudentData(id);
        } else {
            System.out.println("Student id " + id + " not found");
        }
    }

    private static void viewStudentDetails(int id, StudentService service) {
        boolean isStudentExists = isStudentIdExists(id);
        if (isStudentExists) {
            service.deleteStudentData(id);
        } else {
            System.out.println("Student id " + id + " not found");
        }
    }

    private static void viewStudentDetails(StudentService service) {
        service.getAllStudentsData();
    }

    private static boolean isStudentIdExists(int id) {
        Map<Integer, Student> studentMap = StudentRepository.getMap();
        return studentMap.containsKey(id);
    }


}