import java.util.*;

public class Main25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Electronics - 10% discount");
        System.out.println("2. Clothing - 20% discount");
        System.out.println("3. Grocery - 5% discount");

        System.out.print("Enter category: ");
        int choice = sc.nextInt();

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        double discount;

        switch (choice) {
            case 1:
                discount = price * 0.10;
                break;
            case 2:
                discount = price * 0.20;
                break;
            case 3:
                discount = price * 0.05;
                break;
            default:
                System.out.println("Invalid category");
                return;
        }

        System.out.println("Discount = " + discount);
        System.out.println("Final Bill = " + (price - discount));
    }
}