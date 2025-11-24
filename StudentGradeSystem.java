import java.util.Scanner;

class Student {
    private String name;
    private int[] marks = new int[3];
    private double average;
    private String grade;

    // Constructor
    public Student(String name, int m1, int m2, int m3) {
        this.name = name;
        this.marks[0] = m1;
        this.marks[1] = m2;
        this.marks[2] = m3;
        calculateAverage();
        calculateGrade();
    }

    // Calculate average
    private void calculateAverage() {
        int sum = marks[0] + marks[1] + marks[2];
        average = sum / 3.0;
    }

    // Calculate grade
    private void calculateGrade() {
        if (average >= 75)
            grade = "A";
        else if (average >= 60)
            grade = "B";
        else if (average >= 40)
            grade = "C";
        else
            grade = "Fail";
    }

    // Display report
    public void displayReport() {
        System.out.println("\n--- Student Report ---");
        System.out.println("Name       : " + name);
        System.out.println("Marks      : " + marks[0] + ", " + marks[1] + ", " + marks[2]);
        System.out.printf("Average    : %.2f%n", average);
        System.out.println("Grade      : " + grade);
    }
}

public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input details
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Mark 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Mark 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Mark 3: ");
        int m3 = sc.nextInt();

        // Create Student object
        Student s = new Student(name, m1, m2, m3);

        // Display report
        s.displayReport();

        sc.close();
    }
}
