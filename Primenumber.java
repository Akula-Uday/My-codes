package Uday;
import java.util.Scanner;
public class Primenumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number :");
		int n = sc.nextInt();
		for(int j=1;j<=n;j++) {
		int count=0;
		for(int i=1;i<=j;i++) {
			if(j%i==0 ) {
				count++;
//				
//				break;
//				System.out.println(i);
			}
			
		}
		if(count==2) {
		System.out.print(j+" ");
		}
		
	}
	}
}
