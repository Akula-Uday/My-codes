package Uday;
import java.util.Scanner;
public class TaskArray {
	public static void Anji(int[] a,int sum) {
		for(int i=0;i<a.length;i++) {
			sum += a[i]; 
			if(a[i]%2==0) {
				System.out.println("Even Number :"+a[i]);
			}else {
				System.out.println("Odd :"+a[i]);
			}
		}
		System.out.println(sum);
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Array :");
//		int a = sc.nextInt();
//		int[] arr = new int[a];
		int[] a = {20,30,48,23};
		int sum = 0;
		Anji(a,sum);
	}

}
