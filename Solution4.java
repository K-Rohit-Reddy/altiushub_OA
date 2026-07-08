import java.util.*;
public class Solution4 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println(new Solution().rob(nums));
    }
}
class Solution {
    static int dp[][];
    public int rob(int[] nums) {
        dp=new int[nums.length+1][nums.length+1];
        for(int i[]:dp) Arrays.fill(i,-1);
        return helper(nums,0,-1);
    }
    public int helper(int nums[],int i,int prev){
        if(i==nums.length){
            return 0;
        }
        if(dp[i][prev+1]!=-1) return dp[i][prev+1];
        int max=0,take=0,not_take=0;
        if(prev==-1 || prev!=i-1){
            take=helper(nums, i+1, i)+nums[i];
        }
        not_take=helper(nums,i+1,prev);
        return dp[i][prev+1]=Math.max(take,not_take);
    }
}
