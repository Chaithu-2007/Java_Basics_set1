import java.util.*;

public class Main42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = Math.abs(sc.nextInt());
        int b = Math.abs(sc.nextInt());

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println("GCD = " + a);
    }
}