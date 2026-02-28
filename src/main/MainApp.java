package main;

import dao.*;
import model.Student;
import exception.InvalidStudentDataException;

import java.util.*;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        StudentDAO
        dao = new PostgresStudentDAO();
        

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        addStudent(dao);
                        break;
                    case 2:
                        viewStudents(dao);
                        break;
                    case 3:
                        updateStudent(dao);
                        break;
                    case 4:
                        deleteStudent(dao);
                        break;
                    case 5:
                        System.exit(0);
                }
            } catch (InvalidStudentDataException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("System Error: " + e.getMessage());
            }
        }
    }

    private static void addStudent(StudentDAO dao) throws Exception {

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Mobile: ");
        String mobile = sc.nextLine();

        validate(name, email, mobile);

        Student s = new Student(name, email, age, mobile);
        dao.addStudent(s);
    }

    private static void validate(String name, String email, String mobile)
            throws InvalidStudentDataException {

        if (name.isEmpty() || name.matches("\\d+"))
            throw new InvalidStudentDataException("Invalid Name");

        if (!email.contains("@"))
            throw new InvalidStudentDataException("Invalid Email");

        if (!mobile.matches("\\d{10}"))
            throw new InvalidStudentDataException("Mobile must contain exactly 10 digits");
    }

    private static void viewStudents(StudentDAO dao) throws Exception {
        List<Student> list = dao.getAllStudents();
        list.forEach(System.out::println);
    }

    private static void updateStudent(StudentDAO dao) throws Exception {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Mobile: ");
        String mobile = sc.nextLine();

        validate(name, email, mobile);

        Student s = new Student(id, name, email, age, mobile);
        dao.updateStudent(s);
    }

    private static void deleteStudent(StudentDAO dao) throws Exception {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        dao.deleteStudent(id);
    }
}