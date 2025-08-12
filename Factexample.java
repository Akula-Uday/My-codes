package Uday;
import java.util.Scanner;

public class Factexample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        int original = n;
        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            int fact = 1;

            for (int i = 1; i <= rem; i++) {
                fact *= i;
            }

            sum += fact;
            n = n / 10;
        }

        if (sum == original) {
            System.out.println(original + " is a Strong Number");
        } else {
            System.out.println(original + " is NOT a Strong Number");
        }
    }
}
