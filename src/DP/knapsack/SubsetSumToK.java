package DP.knapsack;

public class SubsetSumToK {
	static boolean[][] dp;
	static boolean function(int n, int k, int[] arr) {
		dp= new boolean[n+1][k+1];
		return f(n,k,arr);
		
	}
	
	static boolean f(int index, int target, int[] arr) {
		if(target==0) {
			return false;
		}
		
		if(index==0) {
			return arr[index]==target;
		}
		
		boolean nottake = f(index-1, target, arr);
		boolean take = false;
		if(arr[index]<=target) {
			take = f(index-1, target-arr[index],arr);
		}
		
		return nottake || take;
	}
	
	static boolean f_dp(int index, int target, int[] arr, boolean[][] dp) {
		if(target==0) {
			dp[index][target] = false;
			return dp[index][target];
		}
		
		if(index==0) {
			dp[index][target] = false;
			return dp[index][target];
		}
		
		boolean nottake = f_dp(index-1, target, arr,dp);
		boolean take = false;
		if(arr[index]<=target) {
			take = f_dp(index-1, target-arr[index],arr,dp);
		}
		dp[index][target] = nottake || take;
		return dp[index][target];
	}

}
