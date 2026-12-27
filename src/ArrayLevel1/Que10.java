package ArrayLevel1;
import java.util.Scanner;
public class Que10 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a positive integer: ");
            int number = sc.nextInt();

            // Check positive integer
            if (number <= 0) {
                System.out.println("Error: Please enter a positive integer.");
                return;
            }

            // Create String array
            String[] results = new String[number + 1];

            // Store FizzBuzz results
            for (int i = 0; i <= number; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    results[i] = "FizzBuzz";
                } else if (i % 3 == 0) {
                    results[i] = "Fizz";
                } else if (i % 5 == 0) {
                    results[i] = "Buzz";
                } else {
                    results[i] = String.valueOf(i);
                }
            }

            // Display array results
            for (int i = 0; i <= number; i++) {
                System.out.println("Position " + i + " = " + results[i]);
            }

            sc.close();
        }
    }


