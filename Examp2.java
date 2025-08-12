package Uday;

import java.util.Scanner;
public class Examp2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=i;j++) {
				if(j==1 || i==j) {
					System.out.print("*  ");
				}
				else {
					System.out.print("   ");
				}
			}
			System.out.println();
		}
		for(int i=num;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				if(j==1 || i==j) {
					System.out.print("*  ");
				}
				else {
					System.out.print("   ");
				}
			}
			System.out.println();
		}
	}

}
