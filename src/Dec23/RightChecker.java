package Dec23;
import java.util.Scanner;
public class RightChecker {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Permission Code: ");
            int code = sc.nextInt();

            System.out.println("Code " + code + " -> View: "
                    + ((code & 1) != 0 ? "Yes" : "No")
                    + " | Edit: "
                    + ((code & 2) != 0 ? "Yes" : "No")
                    + " | Delete: "
                    + ((code & 4) != 0 ? "Yes" : "No"));

            sc.close();
        }
}
