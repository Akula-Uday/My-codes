package Uday;

import java.util.Scanner;
public class Example1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number: ");
		int num = sc.nextInt();
		int rev=0;
		
		while(num>0) {
			int rem = num%10;
			 rev = (num%100)/10;
			num=num/10;
		}
//		System.out.println(rem);
		if(rem>rev) {
			System.out.println("BOUNCING NUMBER");
		}
		else {
			System.out.println("NOT A BOUNCING");
		}
	}

}
