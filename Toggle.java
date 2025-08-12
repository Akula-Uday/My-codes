package Uday;
import java.util.Scanner;
public class Toggle{
	public static void Automorphic(int n,int count,int i) {
		int num = n * n;
		while(n>0) {
			
			n=n/10;
			count++;
		}		
		
		int Final = num%(int)(Math.pow(10,count));
		if(i==Final) {
			System.out.println("Automorphic");
		}
		else {
			System.out.println("Non-Automorphic");

		}
	}
	
	public static void main(String[] aegs) {
		Scanner sc = new Scanner(System.in);
		int count =0;
		System.out.println("Enter a number :");

		int n = sc.nextInt();
		int i=n;
		Automorphic(n,count,i);
	}
}