package ControlFlowL2;

import java.util.Scanner;

class MultiplesWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0 && number < 100) {

            int counter = 100;

            System.out.println("Multiples below 100:");

            while (counter > 0) {

                if (counter % number == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }

                counter--;
            }

        } else {
            System.out.println("Invalid number");
        }
    }
}
