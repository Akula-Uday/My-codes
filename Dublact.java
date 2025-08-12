package Uday;
import java.util.Scanner;
public class Dublact {
	public static void Vinay(String str,String str1,int count) {
		for(int i=0; i<str.length();i++) {
			char ch = str.charAt(i);
			 count=0;
//			 boolean condition = true;
//			 for(int k=0;k<i;k++) {
//				 if(str.charAt(i)==str.charAt(k)) {
//					 condition = false;
//				 }
			 
			 if(str.indexOf(ch)<i) {
				 continue;
			 }
			for(int j=0;j<str.length();j++) {
//				char ch1 = str1.charAt(j);
				if(i!=j && ch==str.charAt(j)) {
					count++;
//					System.out.println((char)j);
				}
				
			}
			System.out.println(str.charAt(i)+" "+count);
//			System.out.println(str.charAt(i));

		}
//		System.out.println(str.charAt(i)+" "+count);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String str= sc.nextLine();
		String str1=str;
		int count=0;
		Vinay(str,str1,count);
		
	}
}
