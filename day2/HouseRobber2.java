package day2;

public class HouseRobber2 {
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
    static int robCircular(int[] house) {
        int n = house.length;
        if (n == 1) return house[0];
        if(n == 2) return Math.max(house[0], house[1]);
        int[] dp1 = new int[n - 1];
        int[] dp2 = new int[n - 1];
        dp1[0] = house[0];
        dp1[1] = Math.max(house[0], house[1]);
        for (int i = 2; i < n - 1; i++) {
            int case1 = dp1[i - 2] + house[i];
            int case2 = dp1[i - 1];
            dp1[i] = Math.max(case1, case2);
        }
        dp2[0] = house[1];
        dp2[1] = Math.max(house[1], house[2]);
        for (int i = 3; i < n; i++) {
            int case1 = dp2[i - 3] + house[i];
            int case2 = dp2[i - 2];
            dp2[i - 1] = Math.max(case1, case2);
        }
        return Math.max(dp1[n - 2], dp2[n - 2]);
    }
    public static void main(String[] args) {
        int[] house = {1, 4, 2,5, 3};
        System.out.println(rob(house) + ", " + robCircular(house));
    }
}
