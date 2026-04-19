package DP.knapsack;

import java.util.Arrays;

public class KnapSack_01 {
	static int[][] dp;
	public static void main(String[] args) {
		int[] wt = {1,3,4,5};
		int[] val = {1,4,5,7};
		int W = 7;
		int n = wt.length;
		dp = new int[n+1][W+1];
		for(int[] arr : dp) {
			Arrays.fill(arr, -1);
		}
		//System.out.println(knapsack(wt, val, W, n));
		System.out.println(knapsack(wt, val, dp, W, n));
		
		
	}
	
	static int knapsack(int[] wt, int[] val, int W, int n) {
		if(W==0 || n==0) {
			return 0;
		}
		
		if(wt[n-1]>W) {
			return knapsack(wt, val, W, n-1);
		}
	
		
		int include = val[n-1] + knapsack(wt, val, W-wt[n-1], n-1);
		int exclude = knapsack(wt, val, W, n-1);
		
		return Math.max(include, exclude);
		
	}
	
	static int knapsack(int[] wt, int[] val, int[][] dp, int W, int n) {
		
		if(n==0 || W==0) {
			return 0;
		}
		
		if(dp[n][W]!=-1) {
			return dp[n][W];
		}
		
		if(wt[n-1]>W) {
			dp[n][W] = knapsack(wt, val, dp, W, n-1);
			return dp[n][W];
		}
		
		int include = val[n-1]+knapsack(wt, val, dp, W-wt[n-1], n-1);
		int exclude = knapsack(wt, val, dp, W, n-1);
		
		dp[n][W] = Math.max(include, exclude);
		
		return dp[n][W];
		
	}
	
	

}
