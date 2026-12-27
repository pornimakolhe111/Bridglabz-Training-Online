package Dec26;

public class RepeatedDivision {
        public static void main(String[] args) {
            int n = 360;
            System.out.print("Prime Factors of " + n + ": [");
            boolean first = true;
            for (int d = 2; d <= n / d; d++) {
                while (n % d == 0) {
                    if (!first) {
                        System.out.print(", ");
                    }
                    System.out.print(d);
                    first = false;

                    n = n / d;
                }
            }
            if (n > 1) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(n);
            }
            System.out.println("]");
        }
}
