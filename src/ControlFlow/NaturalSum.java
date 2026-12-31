package ControlFlow;

import java.util.Scanner;

class NaturalSum
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0) {

            // Sum using for loop
            int sum = 0;

            for (int i = 1; i <= n; i++) {
                sum = sum + i;
            }

            // Sum using formula
            int formula = n * (n + 1) / 2;

            // Display results
            System.out.println("Sum using for loop = " + sum);
            System.out.println("Sum using formula = " + formula);

            // Compare both results
            if (sum == formula) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }

        } else {
            System.out.println("The number " + n +
                    " is not a natural number.");
        }
    }
}
