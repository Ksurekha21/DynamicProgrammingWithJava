package day3;

public class EqualPartition {
    static boolean equalpartition(int[] nums, int target){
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
        int[] nums = {1, 5, 11, 5};
        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        if(sum % 2 != 0){
            System.out.println(false);
            return;
        }
        int target = sum / 2;
        System.out.println(equalpartition(nums, target));
    }
}
