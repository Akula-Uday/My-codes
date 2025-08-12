package Uday;
import java.util.Scanner;
public class Final {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		int c=0,k=0;
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch!=' ') {
				c++;
				if(ch==str.charAt(str.length()-1)) {
					k=Math.max(k,c);
				}
			}
			else {
				k=Math.max(k, c);
				c=0;
			}
		}
		System.out.println(k);
	}

}
