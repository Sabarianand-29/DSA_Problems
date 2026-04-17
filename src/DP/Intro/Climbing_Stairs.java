package DP.Intro;

//https://leetcode.com/problems/climbing-stairs/

public class Climbing_Stairs {
	int ways = 0;
    public int climbStairs(int n) {
        if(n==0){
            return 1;
        }

        if(n==1){
            return 1;
        }

        int prev2 = 1;
        int prev = 1;
        for(int i=2;i<=n;i++){
        ways = prev2 + prev;
        prev2 = prev;
        prev = ways;
        }

        return prev;
    }

}
