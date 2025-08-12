package Uday;
import java.util.Scanner;

public class MethodeExp2 {
    
    public void Lone(int husband, int wife, int sal_wife, int sal_husb) {
        if (husband >= 30 && wife >= 28 && sal_husb >= 70000 && sal_wife >= 30000) {
            System.out.println("LOAN IS APPROVED");
        } else {
            System.out.println("LOAN IS NOT APPROVED");
            if (husband < 30) {
                System.out.println("REASON: HUSBAND AGE IS BELOW 30");
            }
            if (wife < 28) {
                System.out.println("REASON: WIFE AGE IS BELOW 28");
            }
            if (sal_husb < 70000) {
                System.out.println("REASON: HUSBAND SALARY IS BELOW 70K");
            }
            if (sal_wife < 30000) {
                System.out.println("REASON: WIFE SALARY IS BELOW 30K");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("    To Fill this   ");
        System.out.print("Husband Age: ");
        int husband = sc.nextInt();
        
        System.out.print("Husband Salary: ");
        int sal_husb = sc.nextInt();
        
        System.out.print("Wife's Salary: ");
        int sal_wife = sc.nextInt();
        
        System.out.print("Wife Age: ");
        int wife = sc.nextInt();
        
        // Create object and call method
        MethodeExp2 obj = new MethodeExp2();
        obj.Lone(husband, wife, sal_wife, sal_husb);
    }
}
