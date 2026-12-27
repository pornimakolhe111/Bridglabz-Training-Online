package Dec26;

public class MagicSquare {
    public static void main(String[] args) {
        int[][] arr = {{8, 1, 6},
                        {3, 5, 7},
                        {4, 9, 2}
                };

                int target = 0;
                boolean valid = true;

                // First row sum
                for (int j = 0; j < 3; j++) {
                    target = target + arr[0][j];
                }

                // Check all rows
                for (int i = 0; i < 3; i++) {
                    int sum = 0;
                    for (int j = 0; j < 3; j++) {
                        sum = sum + arr[i][j];
                    }

                    if (sum != target) {
                        valid = false;
                        break;
                    }
                }

                // Check all columns
                for (int j = 0; j < 3 && valid; j++) {

                    int sum = 0;

                    for (int i = 0; i < 3; i++) {
                        sum = sum + arr[i][j];
                    }

                    if (sum != target) {
                        valid = false;
                        break;
                    }
                }

                // Check diagonals
                int diagonal1 = 0;
                int diagonal2 = 0;

                if (valid) {
                    for (int i = 0; i < 3; i++) {
                        diagonal1 += arr[i][i];
                        diagonal2 += arr[i][2 - i];
                    }

                    if (diagonal1 != target || diagonal2 != target) {
                        valid = false;
                    }
                }

                if (valid) {
                    System.out.println(
                            "Magic Square Check: Valid (Target Sum: " + target + ")"
                    );
                }
                else {
                    System.out.println("Magic Square Check: Not Magic");
                }
    }
}
