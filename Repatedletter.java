package Uday;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            for (int j = 0; j < str.length(); j++) {
                if (i!=j && ch == str.charAt(j)) {
                    System.out.println(ch);  
                    found = true;
//                    break;
                }
            }
//            if (found) {
//                break;  // Exit outer loop as well
//            }
        }

        if (!found) {
            System.out.println(-1);  // No repeating character found
        }
    }
}
