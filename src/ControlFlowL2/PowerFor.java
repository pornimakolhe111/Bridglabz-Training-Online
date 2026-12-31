package ControlFlowL2;

import java.util.Scanner;

class PowerFor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        if (number > 0 && power > 0) {

            int result = 1;

            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            System.out.println("Power of " + number +
                    " is " + result);

        } else {
            System.out.println("Please enter positive integers.");
        }
    }
}
