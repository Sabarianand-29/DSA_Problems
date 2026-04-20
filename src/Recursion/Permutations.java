package Recursion;

public class Permutations {
	public static void main(String[] args) {
		permutations("", "abc");
		
	}
	
	static void permutations(String p, String up) {
		if(up.isEmpty()) {
			System.out.println(p);
			return;
		}
		
		for(int i=0; i<=p.length(); i++) {
			String l = p.substring(0,i);
			String r = p.substring(i, p.length());
			
			permutations(l+up.charAt(0)+r, up.substring(1));
		}
	}

}
