import java.util.Scanner;

class Student {
    int rollNumber;
    String studentName;
    int[] marks = new int[3];
    double attendance;

    Student(int rollNumber, String studentName, int[] marks, double attendance) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.marks = marks;
        this.attendance = attendance;
    }

    void displayDetails() {

        int total = 0;

        // Calculate total using for loop
        for (int i = 0; i < 3; i++) {
            total += marks[i];
        }

        double average = total / 3.0;

        // Ternary operator for Pass/Fail
        String result = (average >= 50) ? "Pass" : "Fail";

        // Ternary operator for Scholarship
        String scholarship = (average >= 75 && attendance >= 80)
                ? "Eligible"
                : "Not Eligible";

        // Ternary operator for Performance
        String performance = (average >= 85) ? "Excellent" : "Good";

        System.out.println("\nRoll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks[0] + ", " + marks[1] + ", " + marks[2]);
        System.out.println("Attendance: " + attendance + "%");
        System.out.println("Total Marks: " + total);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Result: " + result);
        System.out.println("Scholarship: " + scholarship);
        System.out.println("Performance: " + performance);
        System.out.println("--------------------------------");
    }

    double getAverage() {

        int total = 0;

        for (int i = 0; i < 3; i++) {
            total += marks[i];
        }

        return total / 3.0;
    }
}

public class StudentPerformanceManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array of 5 Student objects
        Student[] students = new Student[5];

        // Input details
        for (int i = 0; i < 5; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Roll Number: ");
            int rollNumber = sc.nextInt();

            sc.nextLine();

            System.out.print("Student Name: ");
            String name = sc.nextLine();

            int[] marks = new int[3];

            for (int j = 0; j < 3; j++) {
                System.out.print("Marks in Subject " + (j + 1) + ": ");
                marks[j] = sc.nextInt();
            }

            System.out.print("Attendance Percentage: ");
            double attendance = sc.nextDouble();

            students[i] = new Student(
                    rollNumber,
                    name,
                    marks,
                    attendance
            );
        }

        // Display all students
        System.out.println("\n========== STUDENT PERFORMANCE ==========");

        for (int i = 0; i < 5; i++) {
            students[i].displayDetails();
        }

        // Find student with highest average
        Student highestStudent = students[0];

        for (int i = 1; i < 5; i++) {
            if (students[i].getAverage() > highestStudent.getAverage()) {
                highestStudent = students[i];
            }
        }

        System.out.println("\n========== TOP PERFORMER ==========");
        System.out.println("Roll Number: " + highestStudent.rollNumber);
        System.out.println("Student Name: " + highestStudent.studentName);
        System.out.printf("Highest Average: %.2f%n",
                highestStudent.getAverage());

        sc.close();
    }
}