// package Uday;

public class Units {
	public static void main(String[] args) {
		int current = 200;
		if(current >= 1 && current <=99) {
			System.out.println((current*2));
		}
		else if(current >=100 && current <=199) {
			System.out.println((int)((current*3)*(0.15))+current);
		}
		else if(current >=200 && current <=399) {
			System.out.println((int)((current*5)*(0.25)) + (current*5));
		}
		
	}

}
