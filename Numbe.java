package Uday;

import java.util.Scanner;
public class Numbe {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				if(i==j||i==n||i==5) {
					System.out.print("* ");
				}
				else {
					System.out.print(" ");
				}
//				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
