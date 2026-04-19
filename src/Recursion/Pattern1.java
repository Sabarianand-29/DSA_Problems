package Recursion;

public class Pattern1 {
	public static void main(String[] args) {
		pattern2(1,1);
		
	}
	
	static void pattern1(int r, int c) {
		if(r<0) {
			return;
		}
		
		if(c<r) {
			System.out.print("*");
			pattern1(r, c+1);
		}else {
			System.out.println();
			pattern1(r-1, 0);
		}
	}
	
	static void pattern2(int r, int c) { // 1,1
		if(r>4) {
			return;
		}
		
		if(r>=c) {
			System.out.print("*");
			pattern2(r, c+1);
		}else {
			System.out.println();
			pattern2(r+1, 1);
		}
		
	}

}
