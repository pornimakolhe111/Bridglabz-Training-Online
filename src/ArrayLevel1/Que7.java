package ArrayLevel1;
import java.util.Scanner;

public class Que7 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int number = sc.nextInt();

            // Check Natural Number
            if (number <= 0) {
                System.out.println("Error: Please enter a natural number.");
                return;
            }

            // Create odd and even arrays
            int[] odd = new int[number / 2 + 1];
            int[] even = new int[number / 2 + 1];

            int oddIndex = 0;
            int evenIndex = 0;

            // Store odd and even numbers
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    even[evenIndex] = i;
                    evenIndex++;
                } else {
                    odd[oddIndex] = i;
                    oddIndex++;
                }
            }

            // Print odd numbers
            System.out.println("Odd Numbers:");
            for (int i = 0; i < oddIndex; i++) {
                System.out.print(odd[i] + " ");
            }

            // Print even numbers
            System.out.println("\nEven Numbers:");
            for (int i = 0; i < evenIndex; i++) {
                System.out.print(even[i] + " ");
            }

            sc.close();
        }
    }


