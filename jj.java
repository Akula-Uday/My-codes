package Uday;
import java.util.Scanner;
public class jj {
	public static void main(String[] args) {
//		System.out.println("");
		Scanner sc = new Scanner(System.in);
		int rem ,rev=0,count=0,temp=0;
		
		 System.out.print("Enter a number: ");
		int num = sc.nextInt();
		 num = temp;
		while(num >0) {
			num/=10;
			count ++;
		}
		System.out.println("Number of Counts:"+count);
//		int num = temp;
		while(temp>0) {
			rem = temp%10;
			rev += Math.pow(rem,count);
			temp=temp/10;
		}
		System.out.println(rev);
		if(num==rev) {
			System.out.println("ARmstrong");
		}
		else {
			System.out.println("Not a Armstromg");
		}
	}
}
