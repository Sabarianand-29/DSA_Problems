package Recursion;

public class Sudsequence {
	public static void main(String[] args) {
		subseq("", "abc");
		
	}
	
	static void subseq(String p, String up) {
		if(up.isEmpty()){
			System.out.println(p);
			return;
		}
		
		subseq(p+up.charAt(0), up.substring(1));
		subseq(p, up.substring(1));
	}

}
