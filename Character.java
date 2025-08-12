package Uday;

public class Character {
	public static void main(String[] args) {
		String a = "Hi Uday";
		String c ="";
		int max=0;
		String[] b=a.split(" ");
		for(String string : b) {
			if(max < string.length()) {
				max=string.length();
				c=string;
			}
		}
		System.out.println(max);
		System.out.println(c);
	}
}
