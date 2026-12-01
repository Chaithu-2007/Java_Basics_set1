import java.util.*;

public class Main43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = Math.abs(sc.nextInt());
        int b = Math.abs(sc.nextInt());

        int x = a;
        int y = b;

        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int gcd = x;
        long lcm = (a == 0 || b == 0) ? 0 : (long) a / gcd * b;

        System.out.println("LCM = " + lcm);
    }
}