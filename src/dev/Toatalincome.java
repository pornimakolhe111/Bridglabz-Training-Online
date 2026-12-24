package dev;

public class Toatalincome {
	public static void main(String[] args) {
		double income = 1400000.00;
        double baseTax = 0;
        double cess, totalTax, netIncome;
        
     // First Slab
        if (income > 300000) {
            baseTax += 0;
        }

        // Second 
        if (income > 300000) {
            baseTax +=  (700000 - 300000 )* 0.05;
        }

        //Third
        if (income > 700000) {
            baseTax += ( 1200000 - 700000) * 0.10;
        }

        // Fourth 
        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
            
        }
        
        cess = baseTax * 0.04;
        totalTax = baseTax + cess;
        netIncome = income - totalTax;

        System.out.printf("Base Tax : Rs %.2f%n", baseTax);
        
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netIncome);
	}
}
