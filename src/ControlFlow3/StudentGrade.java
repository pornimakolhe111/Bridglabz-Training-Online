package ControlFlow3;

import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physics = sc.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = sc.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = sc.nextDouble();

        double total = physics + chemistry + maths;
        double average = total / 3;
        double percentage = (total / 300) * 100;

        char grade;
        String remarks;

        if (percentage >= 80) {
            grade = 'A';
            remarks = "Above agency-normalized standards";
        }
        else if (percentage >= 70) {
            grade = 'B';
            remarks = "At agency-normalized standards";
        }
        else if (percentage >= 60) {
            grade = 'C';
            remarks = "Below, but approaching agency-normalized standards";
        }
        else if (percentage >= 50) {
            grade = 'D';
            remarks = "Well below agency-normalized standards";
        }
        else if (percentage >= 40) {
            grade = 'E';
            remarks = "Too below agency-normalized standards";
        }
        else {
            grade = 'R';
            remarks = "Remedial standards";
        }

        System.out.println("\n----- Student Result -----");
        System.out.printf("Total Marks: %.2f / 300%n", total);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);
    }
}