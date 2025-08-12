package Uday;

import java.util.Scanner;
public class Example3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		for(int i=0;i<=num;i++) {
			for(int j=0;j<=num-i;j++) {
				System.out.print(" ");
			}
			for(int k=0;k<=num;k++) {
				if(i==0 || i==num || k==0 || k==num) {
				System.out.print("* ");
			}else {
				System.out.print("  ");
			}
			}
			System.out.println();
		}
	}

}
