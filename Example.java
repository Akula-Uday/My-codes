package Uday;
import java.util.Scanner;

public class Example {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rem, rev = 0, count = 0;

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = num;

        
        while (temp > 0) {
            temp /= 10;
            count++;
        }

        System.out.println("Number of digits: " + count);

        temp = num; 

        
        while (temp > 0) {
            rem = temp % 10;
            rev += Math.pow(rem, count);
            temp /= 10;
        }

        System.out.println("Sum of digits^count: " + rev);

        if (num == rev) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}
