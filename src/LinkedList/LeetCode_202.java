package LinkedList;

public class LeetCode_202{

//https://leetcode.com/problems/happy-number/
    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;

        do{
            slow = square(slow);
            fast = square(square(fast));
        }while(slow!=fast);

        if(slow==1){
            return true;
        }
        return false;
        
    }

    int square(int n){
        int  ans = 0;

        while(n!=0){
            int rem = n%10;
            n/=10;
            ans+= rem*rem;
        }

        return ans;
    }}