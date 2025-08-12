package Uday;
import java.util.Scanner;
public class Bitmanupulation {
	public static void Mahipal(int n,String a,int j, int k,int d) {
		while(n>0) {
			if(n%2==0) {
				k++;
				a='0'+a;
			}
			else {
				a="1"+a;
				j++;
			}
			n=n/2;
		}
		System.out.println("Binary Bits of "+d+" :"+a);
		System.out.println("Count Of Set :"+j);
		System.out.println("Count Of Non-Set :"+k);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number :");
		int n = sc.nextInt();
		int d=n;
		String a = "";
		int k=0;
		int j=0;
		Mahipal( n,a, j, k,d);
	}
}
