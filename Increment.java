package Uday;
import java.util.Scanner;
public class Increment {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		int count=0,count1=0,d=0;
		int temp = num;
		while(temp>0) {
			temp/=10;
		count1++;
		}
		while(num>9) {
			int rem = num%10;
			int rem1 = (num%100)/10;
			num = num/10;
			if(rem>rem1) {
			count++;
			}
			if(rem<rem1){
				d++;
			}
		}
		if((count1-1)==d) {
			System.out.println("decrement");
		}
		else if(count==(count1-1)){
			System.out.println("increment");
		}
		else {
			System.out.println("Bouncing");
		}
	}

}
