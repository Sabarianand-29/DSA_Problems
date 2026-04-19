package Recursion;

public class Nto1 {
	public static void main(String[] args) {
		System.out.println(factorial(5));
	}
	
	static void fn(int n) {
		if(n==0) {
			return;
		}
		
		System.out.println(n);
		fn(n-1);
	}
	
	static void fnRev(int n) {
		if(n==0) {
			return;
		}
		
		fnRev(n-1);
		System.out.println(n);
	}
	
	static int factorial(int n) {
		if(n==1) {
			return 1;
		}
		
		return n * factorial(n-1);
	}
	
	

}
