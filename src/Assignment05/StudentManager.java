package Assignment05;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentManager {
    private final ArrayList<Student> studentList;

    public StudentManager() {
        studentList = new ArrayList<>();
    }

    public void addStudent(Student student) {
        studentList.add(student);
    }

    public boolean removeStudent(int studentId) {
        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getStudentId() == studentId) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public Student findStudent(int studentId) {
        for (Student s : studentList) {
            if (s.getStudentId() == studentId) {
                return s;
            }
        }
        return null;
    }

    public void printAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students in the list.");
            return;
        }
        for (Student s : studentList) {
            System.out.println(s);
            System.out.println("----------------------");
        }
    }

    public double getAverageGpa() {
        if (studentList.isEmpty()) {
            return 0.0;
        }
        double totalGpa = 0.0;
        for (Student s : studentList) {
            totalGpa += s.getGpa();
        }
        return totalGpa / studentList.size();
    }
}
