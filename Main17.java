import java.util.*;

public class Main17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks = sc.nextInt();

        if (marks >= 35 && marks <= 100)
            System.out.println("Pass");
        else if (marks >= 0 && marks < 35)
            System.out.println("Fail");
        else
            System.out.println("Invalid marks");
    }
}