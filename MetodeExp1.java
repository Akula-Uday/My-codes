package Uday;
import java.util.Scanner;
public class MetodeExp1 {
	public static void Subject(int sub1,int sub2,int sub3) {
		if(sub1 >= 35 && sub2 >=35 && sub3 >= 35 ) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sub1 = sc.nextInt();
		int sub2 = sc.nextInt();
		int sub3 = sc.nextInt();
		
		Subject(sub1,sub2,sub3);
		
	}
}
