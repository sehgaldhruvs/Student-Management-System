import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    // Save student records
    public static void saveStudents(ArrayList<Student> students) {

        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {
                writer.write(
                    s.getId() + "," +
                    s.getName() + "," +
                    s.getAge() + "," +
                    s.getMarks() + "\n"
                );
            }

            writer.close();

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    // Load student records
    public static ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader("students.txt")
            );

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                double marks = Double.parseDouble(data[3]);

                Student s = new Student(id, name, age, marks);

                students.add(s);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("No previous records found.");

        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Error reading student records.");
        }

        return students;
    }
}