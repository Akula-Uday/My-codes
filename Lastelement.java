package Uday;
import java.util.Scanner;
public class Lastelement {
//	public static void 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		
		String a =sc.nextLine();
//		String a=a.split();
		int count=0;
		for(int i=a.length()-1;i>=0;i--) {
			if(a.charAt(i)!=' ') {
				count++;
			}else {
				break;
			}
		}
		System.out.println(count);
	}
}
