package Uday;
import java.util.Scanner;
public class Comparegion {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str1 = sc.nextLine();
		String str2 = sc.nextLine();
		int count = 0,count1=0;
		if(str1.length()!=str2.length()) {
			System.out.println(false);
		}
		for(int i=0;i<str1.length();i++) {
			char ch = str1.charAt(i);
			for(int j=0;j<str2.length();j++) {
				if(str1.charAt(i)==str2.charAt(j)) 
					count++;
					
				if(str2.charAt(j)==str1.charAt(i))
					count1++;
			}
		}
			if(count!=count1) {
				System.out.println(false);
				
			}else {
				System.out.println(true);
			}
		}
//		System.out.println(true);
	}

//}
