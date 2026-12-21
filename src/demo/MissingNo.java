package demo;

public class MissingNo {
	public static void main(String[] args) {
		int[] arr = {1, 2, 4, 5, 6};

        int n = arr.length + 1;

        // Expected sum
        int expectedSum = n * (n + 1) / 2;

        // Actual sum
        int actualSum = 0;

        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        // Missing number
        int missing = expectedSum - actualSum;

        System.out.println("Missing Seal Number: " + missing);
	}
}
