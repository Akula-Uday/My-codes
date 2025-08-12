package Uday;
import java.util.Scanner;
public class PatternExp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int num = sc.nextInt();
		
		for(int i=0;i<=num;i++) {
			for(int j=0;j<=num-1;j++) {
				System.out.print(" ");
			}
				for(int k=0;k<=1;k++) {
					System.out.print("*");
				}
			
			System.out.println();
		}
		
	}

}
