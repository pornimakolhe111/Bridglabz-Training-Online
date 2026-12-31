package Dec28;
import java.util.Scanner;
public class WatrBill {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter water usage: ");
            double usage = sc.nextDouble();

            double charge = 0;
            double levy = 0;

            // Step 1: Calculate slab charges
            if (usage <= 20) {
                charge = usage * 15;
            }
            else if (usage <= 50) {
                charge = (20 * 15) + (usage - 20) * 28;
            }
            else {
                charge = (20 * 15) + (30 * 28)
                        + (usage - 50) * 42;
            }

            // Step 2: Rebate
            if (usage < 15) {
                charge = charge - 100;
            }

            // Step 3: Levy
            if (usage > 60) {
                levy = charge * 12 / 100;
            }

            // Step 4: Total bill
            double total = charge + levy;

            System.out.printf("Usage Charge: Rs %.2f%n", charge);
            System.out.printf("Levy: Rs %.2f%n", levy);
            System.out.printf("Total: Rs %.2f%n", total);

            sc.close();
        }
    }


