package Uday;
import java.util.Scanner;
public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str =sc.nextLine().toLowerCase();
//		boolean ispalindrome = true;
//		int n = str.length();
//		for(int i=0;i<n;i++) {
//			if(str.charAt(i)!=str.charAt(n-1-i)) {
//				ispalindrome = false;
//				break;
//			}
//}
//		if(ispalindrome) {
//			System.out.println(true);
//			
//		}
//		else {
//			System.out.println(false);
//		}
		int count=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)!=str.charAt(str.length()-1-i)) {
				count++;
				break;
			}
		}
		if(count==0) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		
}
}
