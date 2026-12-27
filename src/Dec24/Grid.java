package Dec24;

public class Grid {

    public class Main {
        public static void main(String[] args) {
            int grid[][] = {{1, 1, 1},
                    {1, 0, 1},
                    {1, 1, 1}
            };
            int rows = 3;
            int cols = 3;

            boolean zeroRow[] = new boolean[rows];
            boolean zeroCol[] = new boolean[cols];

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {

                    if (grid[i][j] == 0) {
                        zeroRow[i] = true;
                        zeroCol[j] = true;
                    }
                }
            }
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {

                    if (zeroRow[i] || zeroCol[j]) {
                        grid[i][j] = 0;
                    }
                }
            }
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(grid[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

}
