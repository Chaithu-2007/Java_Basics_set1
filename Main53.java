import java.util.*;

class Main53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[10];

        System.out.println("Enter 10 elements:");

        System.out.println("Array elements:");

        for (int i = 0; i < 10; i++) {
             arr[i] = sc.nextInt();
            System.out.print(arr[i] + " ");
        }
    }
}