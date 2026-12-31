package Dec28;

public class GridSum {
        public static void main(String[] args) {

            int[][] a = {
                    {1, 2, 3, 4},
                    {5, 6, 7, 8},
                    {9, 10, 11, 12}
            };

            int borderSum = 0;
            int interiorSum = 0;

            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {

                    if (i == 0 || i == a.length - 1 ||
                            j == 0 || j == a[i].length - 1) {

                        borderSum = borderSum + a[i][j];
                    }
                    else {
                        interiorSum = interiorSum + a[i][j];
                    }
                }
            }
            System.out.println("Outer Border Sum: " + borderSum);
            System.out.println("Interior Sum: " + interiorSum);
        }
    }

