package ArrayLevel1;
import java.util.Scanner;
public class Que6 {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // Create array of 11 players
            double heights[] = new double[11];

            double sum = 0.0;
            double mean;

            // Take input from user
            System.out.println("Enter heights of 11 players:");

            for (int i = 0; i < heights.length; i++) {
                System.out.print("Player " + (i + 1) + ": ");
                heights[i] = sc.nextDouble();
            }

            // Calculate sum of heights
            for (int i = 0; i < heights.length; i++) {
                sum = sum + heights[i];
            }

            // Calculate mean
            mean = sum / 11;

            // Display result
            System.out.println("Total Height: " + sum);
            System.out.printf("Mean Height: %.2f%n", mean);

            sc.close();
        }
    }


