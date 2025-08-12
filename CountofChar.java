package Uday;
import java.util.Scanner;

public class CountofChar {
    public static void countCase(String str,int count,String str1) {
        int upper = 0;
        int lower = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 65 && ch <= 90) {
                upper++;
//                System.out.println((char)(str+32));
            } else if(ch >=97 && ch <= 122){
                lower++;
            }else {
            	count++;
            }
        }
//        String name = str.toLowerCase();
//        String name1 = str.toUpperCase();
//        System.out.println(name);
//        System.out.println(name1);
        System.out.println("Spaces :"+count);

        System.out.println("Uppercase letters: " + upper);
        System.out.println("Lowercase letters: " + lower);
        for(int j=0;j<str1.length();j++) {
        	char ch1 = str1.charAt(j);
        	if(ch1>=65 && ch1<=90) {
        		System.out.print((char)(ch1+32));
        	}else {
        		System.out.print((char)(ch1-32));
        	}
        }
    
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String name=str;
        String name1 = str;
        String str1 = str;
        int count=0;
        countCase(str,count,str1);
    }
}
