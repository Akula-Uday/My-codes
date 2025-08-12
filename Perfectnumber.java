package Uday;
import java.util.Scanner;
public class Perfectnumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number :");
		int n = sc.nextInt();
		int sum = 0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0 ) {
				 sum+=i;
			}
		}
		if(n==sum) {
			System.out.println("Perfect Number :"+sum);
		}
		else {
			System.out.println("Not a Perfect Number !");
		}
//		System.out.println(sum);
	}
}