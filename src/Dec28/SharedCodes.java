package Dec28;
import java.util.*;
public class SharedCodes {

        public static void main(String[] args) {

            int[] A = {10, 20, 20, 30, 50};
            int[] B = {20, 30, 30, 40, 50};
            int i = 0, j = 0;
            int last = -1;

            ArrayList<Integer> result = new ArrayList<>();

            while (i < A.length && j < B.length) {
                if (A[i] == B[j]) {

                    if (last != A[i]) {
                        result.add(A[i]);
                        last = A[i];
                    }
                    i++;
                    j++;
                }
                else if (A[i] < B[j]) {
                    i++;
                }
                else {
                    j++;
                }
            }
            System.out.println("Unique Shared Codes: " + result);
        }
    }

