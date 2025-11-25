import java.util.Scanner;

public class StudentGradeManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input student details
        System.out.print("Enter student's name: ");
        String studentName = scanner.nextLine();

        double[] grades = new double[5];
        System.out.println("Enter grades for 5 subjects:");
        for (int i = 0; i < grades.length; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            grades[i] = scanner.nextDouble();
        }

        // Calculate average grade
        double average = calculateAverage(grades);

        // Determine grade category
        char gradeCategory = determineGradeCategory(average);

        // Display results
        System.out.println("\nStudent Name: " + studentName);
        System.out.printf("Average Grade: %.2f\n", average);
        System.out.println("Grade Category: " + gradeCategory);

        scanner.close();
    }

    // Method to calculate the average grade
    public static double calculateAverage(double[] grades) {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }

    // Method to determine the grade category
    public static char determineGradeCategory(double average) {
        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}