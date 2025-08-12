package Uday;
import java.util.Scanner;
public class LongestWord {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		int count=0;
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch==' ' || ch!=' ') {
				count++;
			}
			
		}
		System.out.println(count);
	}
}
