package Uday;
import java.util.Scanner;
public class Equlateral {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		int temp=n;
		int sum=0;

		while (n > 0) {
			int fact =1;
            int rem = n % 10;
            for (int i = 1; i <= rem; i++) {
                fact *= i;
            }

            sum += fact;
            n = n / 10;
        }
			if(temp==sum) {
        System.out.println("It is a Strong Number :" + sum);
			}else {
				System.out.println("It is not a Strong Numner !");
			}
	}

}
