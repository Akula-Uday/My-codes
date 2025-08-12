package Uday;

public class Uday1 {

	public static void main(String[] args) {
		int husband = 20,wife=18;
		int sal_husb = 70000;
		int sal_wife = 30000;
		
		if(husband >= 30 && wife >= 28 && sal_husb >=70000 && sal_wife >= 30000) {
			System.out.println("LONE IS APPROVES");
		}
		else {
			System.out.println("LONE IS NOT APPROVES");
			if(husband < 30) {
				System.out.println("REASON: HUSBAND AGE IS BELOW 30");
			}
			if(wife < 28) {
				System.out.println("REASON: WIFE AGE IS BELOW 28");
			}
			if(sal_husb < 70000) {
				System.out.println("REASON: HUSBAND SALARY IS BELOW 70K");
			}
			if(sal_wife < 30000) {
				System.out.println("REASON: WIFE SALARY IS BELOW 30k");
			}
		}

	}

}
