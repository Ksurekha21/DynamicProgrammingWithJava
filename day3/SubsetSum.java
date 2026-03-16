package day3;
public class SubsetSum {
    static boolean subsetSum(int[] nums, int target){
        int n = nums.length;
        boolean[][] dp = new boolean[n+1][target+1];
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= target; j++){
                if(nums[i-1] <= j){
                    dp[i][j] = dp[i-1][j] || dp[i-1][j - nums[i-1]];
                }
                else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][target];
    }
    public static void main(String[] args) {
        int[] nums = {3, 34, 4, 12, 5, 2};
        int target = 9;
        System.out.println(subsetSum(nums, target));
    }
}