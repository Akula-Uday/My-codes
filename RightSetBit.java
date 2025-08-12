package Uday;
import java.util.Scanner;
public class RightSetBit {
	public static void Mahipal(int n,int count) {
		while(n>0) {
			 n = n&(n-1);
			count++;
		}
		System.out.println("Enter a Number :"+count);
		System.out.println("Enter a Number :"+n);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number :");
		int n = sc.nextInt();
		int count = 0;
		Mahipal(n,count);
	}
}
