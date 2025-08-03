import java.util.Scanner;

public class Solution1 {
    static int B, H;
    static boolean isValid;

    static {
        Scanner sc = new Scanner(System.in);
        B = sc.nextInt();
        H = sc.nextInt();
        if (B > 0 && H > 0) {
            isValid = true;
        } else {
            System.out.println("java.lang.Exception: Breadth and height must be positive");
            isValid = false;
        }
    }

    public static void main(String[] args) {
        if (isValid) {
            int area = B * H;
            System.out.println(area);
        }
    }
}
    