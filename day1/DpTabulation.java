package day1;
public class DpTabulation {
    static int fib(int n){
        int[] dp = new int[n+1];
        dp[0] = 0;
        if(n > 0)
            dp[1] = 1;
        for(int i = 2; i <= n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
    static int trib(int n){
        int[] dp = new int[n+1];
        dp[0] = 0;
        if(n > 0)
            dp[1] = 1;
        if(n > 1)
            dp[2] = 1;
        for(int i = 3; i <= n; i++){
            dp[i] = dp[i-1] + dp[i-2] + dp[i-3];
        }
        return dp[n];
    }
    public static void main(String[] args){
        int n = 5;
        System.out.println("Fibonacci: " + fib(n));
        System.out.println("Tribonacci: " + trib(n));
    }
    
}
