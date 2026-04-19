package Recursion;

public class SumOfDigits {
	public static void main(String[] args) {
		System.out.println(SOD(1230));
		
	}
	
	static int SOD(int n) {
		if(n<=1) {
			return n;
		}
		
		int digit = n%10;
		
		return digit + SOD(n/10);
	}

}
