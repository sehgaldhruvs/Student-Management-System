public class Student {

    private int id;
    private String name;
    private int age;
    private double marks;

    public Student(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
    public String getName() {
    return name;
}

public int getAge() {
    return age;
}

public double getMarks() {
    return marks;
}

    public int getId() {
        return id;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
    public void setMarks(double marks) {
    if (marks >= 0 && marks <= 100) {
        this.marks = marks;
        System.out.println("Marks updated successfully!");
    } else {
        System.out.println("Invalid marks!");
    }
}
public String calculateGrade() {

    if (marks >= 90) {
        return "A+";
    } 
    else if (marks >= 80) {
        return "A";
    } 
    else if (marks >= 70) {
        return "B";
    } 
    else if (marks >= 60) {
        return "C";
    } 
    else if (marks >= 50) {
        return "D";
    } 
    else {
        return "F";
    }
}
}