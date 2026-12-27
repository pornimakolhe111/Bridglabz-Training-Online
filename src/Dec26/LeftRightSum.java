package Dec26;

public class LeftRightSum {
    public static void main(String[] args) {
                int[] arr = {1, 7, 3, 6, 5, 6};

                int totalSum = 0;
                int leftSum = 0;

                //total sum
                for (int i = 0; i < arr.length; i++) {
                    totalSum = totalSum + arr[i];
                }

                boolean found = false;

                //balance point
                for (int i = 0; i < arr.length; i++) {
                    int rightSum = totalSum - leftSum - arr[i];
                    if (leftSum == rightSum) {
                        System.out.println(
                                "Balance Point: Slot " + (i + 1) +
                                        " (Weight: " + arr[i] + ")"
                        );
                        found = true;
                        break;
                    }
                    leftSum = leftSum + arr[i];
                }
                if (!found) {
                    System.out.println("No Balance Point");
                }
    }
}
