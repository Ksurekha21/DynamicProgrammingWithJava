package day2;
public class HouseRobber1{
    static int rob(int[] house) {
        int n = house.length;
        if (n == 1) return house[0];
        if(n == 2) return Math.max(house[0], house[1]);
        int[] dp = new int[n];
        dp[0] = house[0];
        dp[1] = Math.max(house[0], house[1]);
        for (int i = 2; i < n; i++) {
            int case1 = dp[i - 2] + house[i];
            int case2 = dp[i - 1];
            dp[i] = Math.max(case1, case2);
        }
        return dp[n - 1];
    }
    public static void main(String[] args) {
        int[] house = {1, 4, 2,5, 3};
        System.out.println(rob(house)); 
    }
}