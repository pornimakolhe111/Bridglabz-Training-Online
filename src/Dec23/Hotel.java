package Dec23;

public class Hotel {
        public static void main(String[] args) {

            char room = 'D';
            int nights = 3;

            boolean peakSeason = true;
            boolean weekend = true;
            boolean breakfast = true;

            double baseRate = 0;

            // Room Type
            if (room == 'S') {
                baseRate = 2500;
            }
            else if (room == 'D') {
                baseRate = 4000;
            }
            else if (room == 'U') {
                baseRate = 7000;
            }
            else {
                System.out.println("Invalid Room Type");
                return;
            }

            // Peak Season Charges
            if (peakSeason) {
                baseRate = baseRate + (baseRate * 0.25);
            }

            // Extra Charges
            double extra = 0;

            if (weekend) {
                extra = extra + 500;
            }

            if (breakfast) {
                extra = extra + 350;
            }

            // Nightly Rate
            double nightlyRate = baseRate + extra;

            // Total Bill
            double total = nightlyRate * nights;

            System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
            System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
        }
    }

