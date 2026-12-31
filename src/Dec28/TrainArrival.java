package Dec28;
import java.util.Scanner;
public class TrainArrival {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter departure hour: ");
            int hour = sc.nextInt();

            System.out.print("Enter departure minute: ");
            int minute = sc.nextInt();

            System.out.print("Enter travel duration: ");
            int duration = sc.nextInt();

            int totalMinutes = (hour * 60) + minute; //time into minutes

            totalMinutes = totalMinutes + duration; //Add travel duration

            int days = totalMinutes / 1440; //Calculate days

            int remaining = totalMinutes % 1440; //Calculate remaining minutes

            int arrivalHour = remaining / 60;  //Convert into hours and minutes
            int arrivalMinute = remaining % 60;

            System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                    arrivalHour, arrivalMinute, days);

            sc.close();
        }
    }


