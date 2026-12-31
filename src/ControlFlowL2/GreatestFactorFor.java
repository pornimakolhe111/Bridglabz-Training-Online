package ControlFlowL2;

import java.util.Scanner;

class GreatestFactorFor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 1) {

            int greatestFactor = 1;

            for (int i = number - 1; i >= 1; i--) {

                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            System.out.println("Greatest factor is " + greatestFactor);

        } else if (number == 1) {
            System.out.println("Greatest factor is 1");
        } else {
            System.out.println("Please enter a positive integer.");
        }
    }
}
