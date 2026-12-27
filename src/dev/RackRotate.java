package dev;

public class RackRotate {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50, 60};
        int k = 2;
        int n = arr.length;

        k = k % n;

        System.out.print("Updated Shelf: ");

        for (int i = k; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}



