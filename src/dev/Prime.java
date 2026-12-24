package dev;

public class Prime {


    public static void main(String[] args) {

        int count = 0;

        System.out.print("Primes (10-30): ");

        for (int n = 10; n <= 30; n++) {

            int c = 0;

            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    c++;
                }
            }

            if (c == 2) {
                System.out.print(n + " ");
                count++;
            }
        }

        System.out.println("\nCount: " + count);
    }
}


