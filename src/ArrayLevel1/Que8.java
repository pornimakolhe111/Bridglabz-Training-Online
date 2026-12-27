package ArrayLevel1;
import java.util.Scanner;
public class Que8 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int number = sc.nextInt();

            if (number <= 0) {
                System.out.println("Error: Please enter a positive number.");
                return;
            }

            int maxFactor = 10;
            int[] factors = new int[maxFactor];
            int index = 0;

            // Find factors and store them in the array
            for (int i = 1; i <= number; i++) {
                if (number % i == 0) {

                    // Check if array is full
                    if (index == maxFactor) {
                        maxFactor = maxFactor * 2;

                        int[] temp = new int[maxFactor];

                        // Copy old array elements into temp
                        for (int j = 0; j < factors.length; j++) {
                            temp[j] = factors[j];
                        }

                        factors = temp;
                    }

                    factors[index] = i;
                    index++;
                }
            }

            // Display factors
            System.out.println("Factors of " + number + " are:");

            for (int i = 0; i < index; i++) {
                System.out.print(factors[i] + " ");
            }

            sc.close();
        }
    }


