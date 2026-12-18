package lv2;

public class 피보나치_수 {
    private int fibo(int num) {
        int[] dp = new int[100001];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i < 100001; i++) {
            dp[i] = (dp[i - 1] + dp[i - 2]) % 1234567;
        }

        return dp[num];
    }

    public int solution(int n) {
        return fibo(n);
    }
}
