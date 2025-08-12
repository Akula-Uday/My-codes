package Uday;

import java.util.Scanner;
public class Rambus {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a Number :");
			int num = sc.nextInt();
//			for(int i=1; i<=num;i++) {
////				for(int k=1;k)
//				for(int j=1;j<=5;j++) {
//					if(i==1||i==num||j==1||j==num) {
//					System.out.printf("*");
//					}
//					else {
//						System.out.printf(" ");
//					}
//				}
//				System.out.println();
//			}
//			for(int i=1;i<=num;i++) {
//				for(int j=1;i<=num-i;j++) {
//					if(i==1||i==num||j==1||j==num) {
//						System.out.print("**");}
//					else {
//						System.out.print(" ");
//					}
//				}
//			}
			for(int i=1;i<=num;i++) {
				for(int j=1;j<=i;j++){
					if(j==1|| i==num|| i==j) {
					System.out.print("*");
					}else {
						System.out.println(" ");
					}
			}
		}
		}
	}

