import java.util.List;

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        if(n == 1) {
            return triangle.get(0).get(0);
        }
        int[][] dp = new int[n][];
        for(int i = 1; i <= n; i++) {
            dp[i - 1] = new int[i];
        }
        int res = Integer.MAX_VALUE;
        dp[0][0] = triangle.get(0).get(0);
        for(int i = 1; i < n; i++) {
            for(int j = 0; j < dp[i].length; j++) {
                int s1 = j == 0 ? Integer.MAX_VALUE : triangle.get(i).get(j) + dp[i - 1][j - 1];
                int s2 = j == dp[i].length - 1 ? Integer.MAX_VALUE : triangle.get(i).get(j) + dp[i - 1][j];
                dp[i][j] = Math.min(s1, s2);
                if(i == n - 1) {
                    res = Math.min(res, dp[i][j]);
                }

            }
        }

        return res;
    }
}