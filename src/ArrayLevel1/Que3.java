package ArrayLevel1;
import java.util.Scanner;
public class Que3 {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // Take number from user
            System.out.print("Enter a number: ");
            int number = sc.nextInt();

            // Create array to store multiplication results
            int table[] = new int[10];

            // Calculate multiplication table
            for (int i = 1; i <= 10; i++) {
                table[i - 1] = number * i;
            }

            // Display multiplication table
            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " * " + i + " = " + table[i - 1]);
            }

            sc.close();
        }
    }


