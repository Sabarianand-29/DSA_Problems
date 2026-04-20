package Recursion;

// https://leetcode.com/problems/letter-combinations-of-a-phone-number/submissions/1983405310/

public class LeetCode_17 {
	public static void main(String[] args) {
		phonepad("", "12");
		
	}
	
	static void phonepad(String p, String up) {
		if(up.isEmpty()) {
			System.out.println(p);
			return;
		}
		
		int digit = up.charAt(0) - '0';
		
		for(int i=(digit-1)*3; i< digit*3;i++) {
			phonepad(p+((char)('a'+i)), up.substring(1));
		}
	}

}
