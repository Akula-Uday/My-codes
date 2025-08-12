package Uday;

public class FrequenceNumber {
	public static void main(String[] args) {
		int[] a = {10,10,20,30,24,32,34};
		int count = 0;
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				int n = a[i];
				if(a[i]!=a[j] && n==a[j]) {
					System.out.println(n);
					count++;
				}
			}
			System.out.println(count);
			
		}
	}

}
