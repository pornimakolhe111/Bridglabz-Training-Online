package Dec28;
import java.util.Scanner;
public class ChangeBreakdown {
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter paid amount: ");
            int paid = sc.nextInt();

            System.out.print("Enter ticket fare: ");
            int fare = sc.nextInt();

            // Calculate change
            int change = paid - fare;

            System.out.println("Change Owed: Rs " + change);

            // Denominations
            int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

            // Calculate minimum notes and coins
            for (int i = 0; i < notes.length; i++) {

                int count = change / notes[i];

                if (count > 0) {
                    System.out.print(notes[i] + " x " + count + "|");
                }

                change = change % notes[i];
            }

            sc.close();
        }
    }


