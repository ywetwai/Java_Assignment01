package Assignment05;
import java.util.Scanner;

public final class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        Student student1 = new Student(101, "Alice", "Johnson", 3.8);
        Student student2 = new Student(102, "Bob", "Smith", 3.5);
        Student student3 = new Student(103, "Charlie", "Brown", 3.9);


        manager.addStudent(student1);
        manager.addStudent(student2);
        manager.addStudent(student3);


        manager.printAllStudents();


        System.out.println("Average GPA: " + manager.getAverageGpa() + "\n");


        student2.setGpa(3.7);
        System.out.println("Updated GPA of Bob to 3.7\n");


        Student found = manager.findStudent(103);
        if (found != null) {
            System.out.println("Found student with ID 103: " + found.getStudentFullName() + "\n");
        }


        boolean removed = manager.removeStudent(101);
        System.out.println("Removed student with ID 101? " + removed + "\n");


        System.out.println("Updated student list:");
        manager.printAllStudents();


        int choice = 0;
        while (choice != 7) {
            System.out.println("==========================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM - Main Menu");
            System.out.println("==========================================");
            System.out.println("1. Add New Student");
            System.out.println("2. Remove Student by ID");
            System.out.println("3. Find Student by ID");
            System.out.println("4. Display All Students");
            System.out.println("5. Calculate Average GPA");
            System.out.println("6. Modify Student GPA/Enrollment");
            System.out.println("7. Exit");
            System.out.println("------------------------------------------");
            System.out.print("Enter your choice (1-7): ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();  // consume newline
                    System.out.print("Enter first name: ");
                    String firstName = scanner.nextLine();
                    System.out.print("Enter last name: ");
                    String lastName = scanner.nextLine();
                    System.out.print("Enter GPA: ");
                    double gpa = scanner.nextDouble();
                    scanner.nextLine();
                    Student newStudent = new Student(id, firstName, lastName, gpa);
                    manager.addStudent(newStudent);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter student ID to remove: ");
                    int removeId = scanner.nextInt();
                    scanner.nextLine();
                    boolean isRemoved = manager.removeStudent(removeId);
                    System.out.println(isRemoved ? "Student removed successfully!" : "Student not found.");
                    break;

                case 3:
                    System.out.print("Enter student ID to find: ");
                    int findId = scanner.nextInt();
                    scanner.nextLine();
                    Student s = manager.findStudent(findId);
                    if (s != null) {
                        System.out.println("Student found: " + s.getStudentFullName());
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("All students:");
                    manager.printAllStudents();
                    break;

                case 5:
                    System.out.println("Average GPA: " + manager.getAverageGpa());
                    break;

                case 6:
                    System.out.print("Enter student ID to modify: ");
                    int modId = scanner.nextInt();
                    scanner.nextLine();
                    Student modify = manager.findStudent(modId);
                    if (modify != null) {
                        System.out.print("Enter new GPA: ");
                        double newGpa = scanner.nextDouble();
                        scanner.nextLine();
                        modify.setGpa(newGpa);
                        System.out.print("Is student enrolled? (true/false): ");
                        boolean enrolled = scanner.nextBoolean();
                        scanner.nextLine();
                        modify.setEnrolled(enrolled);
                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 7: // Exit
                    System.out.println("Exiting Student Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}


