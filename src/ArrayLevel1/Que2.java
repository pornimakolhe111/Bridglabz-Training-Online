package ArrayLevel1;
import java.util.Scanner;
public class Que2 {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int num[] = new int[5];

            // Take input from user
            System.out.println("Enter 5 numbers:");

            for (int i = 0; i < num.length; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                num[i] = sc.nextInt();
            }

            // Check Positive, Negative, Zero, Even or Odd
            for (int i = 0; i < num.length; i++) {

                if (num[i] > 0) {

                    System.out.print(num[i] + " is Positive");

                    if (num[i] % 2 == 0) {
                        System.out.println(" and Even");
                    }
                    else {
                        System.out.println(" and Odd");
                    }

                }
                else if (num[i] < 0) {
                    System.out.println(num[i] + " is Negative");
                }
                else {
                    System.out.println("Number is Zero");
                }
            }

            // Compare First and Last Elements
            if (num[0] == num[num.length - 1]) {
                System.out.println("First and Last elements are Equal");
            }
            else if (num[0] > num[num.length - 1]) {
                System.out.println("First element is Greater");
            }
            else {
                System.out.println("First element is Less");
            }

            sc.close();
        }
    }


