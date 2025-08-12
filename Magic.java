package Uday;
import java.util.Scanner;
public class Magic {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//		System.out.println("")
		double Bal = 5000;
		System.out.println("1.Deposite:");
		System.out.println("2.WithDraw Amount:");
		System.out.println("3.Balance Amount:");
		
		int choice = sc.nextInt();
		
		if(choice==1) {
			System.out.println("1.Enter Deposite Amount:");
			int Deposite = sc.nextInt();
			Bal+=Deposite;
			System.out.println("Account Balance :"+Bal);
		}
		else if(choice==2) {
			System.out.println("Enter withdraw Amount:");
			int withdraw = sc.nextInt();
			if(withdraw<=Bal) {
//			Bal-=withdraw;
//			System.out.println("Account Balance:"+Bal);
			}else {
			Bal-=withdraw;
			System.out.println("Account Balance:"+Bal);
			}
			}
		else {
			System.out.println("Balance Amount:"+Bal);
		
			
		}
		
	}

}
