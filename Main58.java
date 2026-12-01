import java.util.*;

public class Main58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter search element: ");
        int key = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < 5; i++) {
            if (arr[i] == key) {
                found = true;
                System.out.println("Element found at position " + (i + 1));
                break;
            }
        }

        if (!found)
            System.out.println("Element not found");
    }
}