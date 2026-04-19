package DP.knapsack;

import java.util.*;

// https://leetcode.com/problems/partition-equal-subset-sum/

public class LeetCode_416 {
	static int dp[][];
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int i : nums){
            totalSum+=i;
        }

        if(totalSum%2!=0){
            return false;
        }

        int target = totalSum/2;
        dp = new int[nums.length][target+1];

        for(int[] arr : dp){
            Arrays.fill(arr, -1);
        }

        return targetSum(nums, nums.length-1, target, dp);
        
    }

    boolean targetSum(int[] nums, int index, int target, int[][] dp){
        if(target==0){
            return true;
        }

        if(index==0){
            return target==nums[index];
        }

        if(dp[index][target]!=-1){
            return dp[index][target]==1;

        }

        boolean nottake = targetSum(nums, index-1, target, dp);
        boolean take = false;
        if(nums[index]<=target){
            take = targetSum(nums, index-1, target-nums[index], dp);
        }

        dp[index][target]= (take|| nottake) ? 1 : 0;

        return dp[index][target]==1;

    }

}
