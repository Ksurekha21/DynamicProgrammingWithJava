package day1;
import java.util.Arrays;
public class Dpmemorization {
    static int[] dp;
    static int fib(int n){
        if(n == 0)
            return 0;
        if(n == 1)
            return 1;
        if(dp[n] != -1)
            return dp[n];
        dp[n] = fib(n-1) + fib(n-2);
        return dp[n];
    }
    static int trib(int n){
        if(n == 0)
            return 0;
        if(n == 1 || n == 2)
            return 1;
        if(dp[n] != -1)
            return dp[n];
        dp[n] = trib(n-1) + trib(n-2) + trib(n-3);
        return dp[n];
    }
    public static void main(String[] args){
        int n = 5;
        dp = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println("Fibonacci: " + fib(n));
        Arrays.fill(dp, -1);
        System.out.println("Tribonacci: " + trib(n));
    }
}