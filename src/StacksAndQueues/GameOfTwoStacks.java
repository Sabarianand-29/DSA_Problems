package StacksAndQueues;

import java.util.Arrays;
import java.util.Scanner;

public class GameOfTwoStacks {
	static int twostacks(int max, int[] a,int[] b) {
		return twostacks(max, a, b, 0, 0)-1;
	}
	
	static int twostacks(int max, int[] a, int[] b, int sum, int count) {
		if(sum>max) {
			return 0;
		}
		
		if(a.length==0 || b.length==0) {
			return count;
		}
		
		int ans1 = twostacks(max, Arrays.copyOfRange(a, 1, a.length), b, sum+a[1], count++);
		int ans2 = twostacks(max, a, Arrays.copyOfRange(b, 1, b.length), sum+b[1], count++);
		
		return Math.max(ans1, ans2);
	}
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int t = in.nextInt();
		int n = in.nextInt();
		int m = in.nextInt();
		int x = in.nextInt();
		
		int[] a = new int[n];
		int[] b = new int[m];
		
		for(int j=0; j<n;j++) {
			a[j] = in.nextInt();
		}
		
		 for (int j = 0; j < m; j++) {
		        b[j] = in.nextInt();
		      }
		      System.out.println(twostacks(x, a, b));
	}

}
