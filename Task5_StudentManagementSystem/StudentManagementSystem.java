import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n--- Student Management Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    scanner.nextLine(); // clear buffer
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Roll Number: ");
                    int roll = scanner.nextInt();
                    scanner.nextLine(); // clear buffer
                    System.out.print("Enter Grade: ");
                    String grade = scanner.nextLine();

                    Student student = new Student(name, roll, grade);
                    studentList.add(student);
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Roll Number to remove: ");
                    int removeRoll = scanner.nextInt();
                    boolean removed = false;

                    for (Student s : studentList) {
                        if (s.getRollNumber() == removeRoll) {
                            studentList.remove(s);
                            removed = true;
                            System.out.println("Student removed successfully.");
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    int searchRoll = scanner.nextInt();
                    boolean found = false;

                    for (Student s : studentList) {
                        if (s.getRollNumber() == searchRoll) {
                            System.out.println("Student Found:");
                            s.displayInfo();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students to display.");
                    } else {
                        System.out.println("--- Student List ---");
                        for (Student s : studentList) {
                            s.displayInfo();
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll Number to edit: ");
                    int editRoll = scanner.nextInt();
                    scanner.nextLine(); // clear buffer
                    boolean edited = false;

                    for (Student s : studentList) {
                        if (s.getRollNumber() == editRoll) {
                            System.out.print("Enter new name: ");
                            String newName = scanner.nextLine();
                            System.out.print("Enter new grade: ");
                            String newGrade = scanner.nextLine();

                            s.setName(newName);
                            s.setGrade(newGrade);
                            System.out.println("Student details updated.");
                            edited = true;
                            break;
                        }
                    }

                    if (!edited) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 6:
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}