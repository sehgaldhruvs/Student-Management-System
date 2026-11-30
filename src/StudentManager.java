
import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    // Validate student details
    public boolean isValidStudent(Student student) {

        if (student.getId() <= 0) {
            System.out.println("Invalid Student ID!");
            return false;
        }

        if (student.getAge() <= 0) {
            System.out.println("Invalid Age!");
            return false;
        }

        if (student.getMarks() < 0 || student.getMarks() > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return false;
        }

        return true;
    }

    // Check duplicate ID
    public boolean isIdExists(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return true;
            }
        }

        return false;
    }

    // Add student
    public void addStudent(Student student) {

        if (!isValidStudent(student)) {
            return;
        }

        if (isIdExists(student.getId())) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // Display students
    public void displayStudents() {

        for (Student s : students) {
            s.displayDetails();
            System.out.println("----------------");
        }
    }

    // Search student
    public void searchStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student Found!");
                s.displayDetails();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Update student
    public void updateStudent(int id, double newMarks) {

        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Invalid marks!");
            return;
        }

        for (Student s : students) {
            if (s.getId() == id) {
                s.setMarks(newMarks);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete student
    public void deleteStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Get students
    public ArrayList<Student> getStudents() {
        return students;
    }

    // Load students
    public void loadStudents(ArrayList<Student> loadedStudents) {
        students.addAll(loadedStudents);
    }
}
