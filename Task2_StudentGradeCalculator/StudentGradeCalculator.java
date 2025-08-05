

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of subjects: ");
        int subjectCount = scanner.nextInt();

        if (subjectCount <= 0) {
            System.out.println("Number of subjects must be greater than zero.");
            return;
        }

        int[] marks = new int[subjectCount];
        int total = 0;

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + " (out of 100): ");
            int mark = scanner.nextInt();

            // Input validation
            while (mark < 0 || mark > 100) {
                System.out.println("Invalid input. Marks should be between 0 and 100.");
                System.out.print("Enter marks for subject " + (i + 1) + ": ");
                mark = scanner.nextInt();
            }

            marks[i] = mark;
            total += mark;
        }

        double average = (double) total / subjectCount;
        String grade;

        // Grade Calculation
        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display results
        System.out.println("\n--- RESULT ---");
        System.out.println("Total Marks: " + total);
        System.out.printf("Average Percentage: %.2f%%\n", average);
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}


