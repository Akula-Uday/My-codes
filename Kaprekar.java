package Uday;
import java.util.Scanner;
public class Kaprekar {
	public static void Number(int n,int count,int s,int b,int n1,int sum,int num) {
//		int num = n * n;
		while(n1>0) {
			n1=n1/10;
			count++;
		}
		while(num>0) {
			 s = num%(int)Math.pow(10, count);
			sum+=s;
			 b = num/(int)Math.pow(10, count);
		}
		if(sum==n) {
			System.out.println("Kaprekar");
		}
		else {
			System.out.println("Non-Kaprekar");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		int count=0,sum=0,s=0,b=0;
		int n1 = n;
		int num = n * n;
		Number(n,count,s,b,n1,sum,num);
		
	}
}
