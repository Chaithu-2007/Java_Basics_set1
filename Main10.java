import java.util.*;

public class Main10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter number: ");
            sum += sc.nextInt();
        }

        System.out.println("Average = " + (sum / 5.0));
    }
}