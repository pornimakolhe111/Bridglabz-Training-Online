package dev;

public class TotalCharge {
	public static void main(String[] args) {
		char zone = 'E';
        int weight = 60;
        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        //Zone Rate
        if (zone == 'N')
            rate = 12;
        
        else if (zone == 'S')
            rate = 15;
        
        else if (zone == 'E')
            rate = 18;
        else if (zone == 'W')
            rate = 14;

        // Base Charge
        double base = weight * rate;

        //Heavy Fee
        double heavy = 0;
        if (weight > 50) {
            heavy = base * 0.10;
        }

        // Hazard Fee
        double hazard = 0;
        if (hazardous) {
            hazard = 500;
        }

        //Total
        double total = base + heavy + hazard;

        //Priority
        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavy);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazard);
        System.out.printf("Priority Total : Rs %.2f%n", total);
	}
}
