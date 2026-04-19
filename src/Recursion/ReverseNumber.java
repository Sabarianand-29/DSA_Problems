package Recursion;

public class ReverseNumber {
	public static void main(String[] args) {
//		reverse2(1234);
//		System.out.println(reverse2(1234));
		int digits = (int)(Math.log10(1234))+1;
		System.out.println(digits);
		
	}
	static int sum ;
	static void reverse(int n) {
		if(n==0) {
			return ;
		}
		
		int rem = (n%10);
		sum = sum*10 + rem;
		reverse(n/10);
		
		return ;
	}
	
	static int reverse2(int n) {
		int digits = (int)(Math.log10(n))+1;
		return helper(n, digits);
	}
	
	private static int helper(int n, int digits) {
		if(n%10==n) {
			return n;
		}
		
		int rem = n%10;
		return rem * (int)(Math.pow(10, digits-1)) + helper(n/10, digits-1);
	}

}
