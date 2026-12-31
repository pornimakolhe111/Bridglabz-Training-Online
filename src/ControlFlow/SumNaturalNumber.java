package ControlFlow;

import java.util.Scanner;

class SumNaturalNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0) {

            // Sum using while loop
            int sum = 0;
            int i = 1;

            while (i <= n) {
                sum = sum + i;
                i++;
            }

            // Sum using formula
            int formula = n * (n + 1) / 2;

            // Display results
            System.out.println("Sum using while loop = " + sum);
            System.out.println("Sum using formula = " + formula);

            // Compare both results
            if (sum == formula) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }

        } else {
            System.out.println("The number " + n + " is not a natural number.");
        }
    }
}
