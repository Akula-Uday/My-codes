package Uday;
import java.util.Scanner;
public class Hcf {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter First Number :");
		int n1 = sc.nextInt();
		System.out.print("Enter Second Number :");
		int n2 = sc.nextInt();
		
		int lcm = (n1>n2) ? n1 : n2 ;
		while(true) {
			if(lcm % n1==0 && lcm % n2==0) {
				System.out.print("LCM of Entered Number :"+lcm);
				break;
			}
			++lcm;
		}
	}
}
