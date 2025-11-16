import java.util.Arrays;
import java.util.*;

public class DP {
    public static int knapsack(int[] wt, int[] val, int W, int n, int[][] dp) {
        // base condition
        if (W == 0 || n == 0) {
            return 0;
        }
        if (dp[n][W] != -1) {
            return dp[n][W];
        }
        if (wt[n - 1] <= W) { // take the weight or don't talk
            dp[n][W] = Math.max(val[n - 1] + knapsack(wt, val, W - wt[n - 1], n - 1, dp),
                    knapsack(wt, val, W, n - 1, dp));
        } else {
            dp[n][W] = knapsack(wt, val, W, n - 1, dp);
        }
        return dp[n][W];
    }

    public static int TDKnapsack(int[] wt, int[] val, int W, int n) {
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= W; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                }
                if (wt[n - 1] <= j) {
                    dp[i][j] = Math.max(val[i - 1] + dp[i - 1][j - wt[i - 1]], dp[i - 1][j]);
                } else if (wt[i - 1] > j) {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][W];
    }

    public static boolean SubsetSum(int[] nums, int k) {
        return helper(nums, k, 0);

    }

    public static boolean helper(int[] nums, int k, int index) {
        if (k == 0) {
            return true;
        }
        if (nums.length == 0 || k < 0 || index == nums.length) {
            return false;
        }

        if (nums[index] <= k) {
            return helper(nums, k - nums[index], index + 1) || helper(nums, k, index + 1);
        } else {
            return helper(nums, k, index + 1);
        }

    }

    public static boolean SubsetSumTD(int[] nums, int k) {
        int n = nums.length;
        boolean[][] dp = new boolean[n + 1][k + 1];

        // Base cases
        for (int i = 0; i <= n; i++)
            dp[i][0] = true; // sum = 0 → true
        for (int j = 1; j <= k; j++)
            dp[0][j] = false; // no elements → false

        // Fill the DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= k; j++) {
                if (nums[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - nums[i - 1]];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][k];
    }

    public static boolean EqualPartitionSum(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum = sum + num;
        }
        int k = sum / 2;
        return EqualPartitionSumHelper(nums, k, 0);
    }

    public static boolean EqualPartitionSumHelper(int[] nums, int k, int index) {
        if (k < 0 || nums.length == 0 || index >= nums.length) {
            return false;
        }
        if (k == 0) {
            return true;
        }
        if (nums[index] <= k) {
            return EqualPartitionSumHelper(nums, k - nums[index], index + 1)
                    || EqualPartitionSumHelper(nums, k, index + 1);
        } else {
            return EqualPartitionSumHelper(nums, k, index + 1);
        }

    }

    public int CountSubSetSum(int[] nums, int k) {
        int n = nums.length;
        int[][] dp = new int[n + 1][k + 1];
        return CountSubSetSum(nums, k, 0, dp);
    }

    public int CountSubSetSum(int[] nums, int k, int index, int[][] dp) { // non zero elements in array
        if (k == 0) {
            return 1;
        }
        if (index == nums.length || k < 0) {
            return 0;
        }
        if (dp[index][k] != -1) {
            return dp[index][k];
        }

        if (nums[index] <= k) {
            dp[index][k] = CountSubSetSum(nums, k - nums[index], index + 1, dp)
                    + CountSubSetSum(nums, k, index + 1, dp);
        } else {
            dp[index][k] = CountSubSetSum(nums, k, index + 1, dp);
        }
        return dp[index][k];
    }

    public int CountSubSetSumTD(int[] nums, int sum) {
        int n = nums.length;
        int dp[][] = new int[n + 1][sum + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;

        }
        for (int j = 1; j <= n; j++) {
            dp[0][j] = 0;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {
                if (nums[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j] + dp[i - 1][j - nums[i - 1]];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][sum];

    }

    public int minimumDifference(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum = sum + num;
        }
        return mindiff(nums, 0, 0, sum);

    }

    public int mindiff(int[] nums, int index, int currsum, int totalsum) {
        if (index == nums.length) {
            return Math.abs(totalsum - 2 * currsum);
        }
        int take = mindiff(nums, index + 1, currsum + nums[index], totalsum);
        int nottake = mindiff(nums, index + 1, currsum, totalsum);

        return Math.min(take, nottake);

    }

    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        int zeroCount = 0;

        for (int num : nums) {
            sum += num;
        }

        // Edge case: target unreachable
        if ((sum + target) % 2 != 0 || sum < Math.abs(target)) {
            return 0;
        }

        int k = (sum + target) / 2;

        // Count 0s separately
        for (int num : nums) {
            if (num == 0)
                zeroCount++;
        }

        int n = nums.length;
        int[][] dp = new int[n + 1][k + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return subsetSum(nums, 0, k, dp) * (int) Math.pow(2, zeroCount);
    }

    public int subsetSum(int[] nums, int index, int k, int[][] dp) {
        if (k == 0)
            return 1;
        if (index == nums.length || k < 0)
            return 0;

        if (dp[index][k] != -1)
            return dp[index][k];

        int count = subsetSum(nums, index + 1, k, dp); // not take
        if (nums[index] != 0 && nums[index] <= k) {
            count += subsetSum(nums, index + 1, k - nums[index], dp); // take only if > 0
        }

        dp[index][k] = count;
        return dp[index][k];
    }

    public int findTargetSumWaysTD(int[] nums, int target) {
        int sum = 0;
        int zeroCount = 0;

        for (int num : nums) {
            sum += num;
        }

        // Edge case: target unreachable
        if ((sum + target) % 2 != 0 || sum < Math.abs(target)) {
            return 0;
        }

        int k = (sum + target) / 2;

        // Count 0s separately
        for (int num : nums) {
            if (num == 0)
                zeroCount++;
        }

        int n = nums.length;
        int[][] dp = new int[n + 1][k + 1];
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1; // sum =0 hence empty subarray
        }
        for (int j = 1; j <= k; j++) {
            dp[0][j] = 0; // have sum but length of array is 0
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= k; j++) {
                if (nums[i - 1] > j || nums[i - 1] == 0) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i - 1][j - nums[i - 1]];
                }
            }
        }

        return dp[n][k] * (int) Math.pow(2, zeroCount);
    }

    public static int coinChangeWays(int[] coins, int amount) {
        return subsetsumcount(coins, amount, 0);

    }

    public static int subsetsumcount(int[] coins, int amount, int index) {
        if (index == coins.length || amount < 0) {
            return 0;
        }
        if (amount == 0) {
            return 1;
        }

        if (coins[index] <= amount) {
            return subsetsumcount(coins, amount - coins[index], index) + subsetsumcount(coins, amount, index + 1);
        } else {
            return subsetsumcount(coins, amount, index + 1);
        }
    }

    public int LCS(String s, String t, int m, int n) {
        if (m == 0 || n == 0) {
            return 0;
        }
        if (s.charAt(m - 1) == t.charAt(n - 1)) {
            return 1 + LCS(s, t, m - 1, n - 1);
        } else {
            return Math.max(LCS(s, t, m - 1, n), LCS(s, t, m, n - 1));
        }
    }

    public String LCSPrint(String s, String t, int m, int n) {
        String dp[][] = new String[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            dp[i][0] = "";
        }
        for (int j = 1; j <= n; j++) {
            dp[0][j] = "";
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + s.charAt(i - 1);
                } else if (dp[i - 1][j].length() > dp[i][j - 1].length()) {
                    dp[i][j] = dp[i - 1][j];

                } else {
                    dp[i][j] = dp[i][j - 1];
                }

            }
        }
        return dp[m][n];

    }
    public static int MCM(int[] arr,int i,int j){
        if(i>=j){
            return 0;

        }
        int mn=Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int temp=MCM(arr, i, k)+MCM(arr, k+1, j)+arr[i-1]*arr[k]*arr[j];
            if(temp<mn){
                mn=temp;
            }
        }
        return mn;
    }

    public static void main(String[] args) {
        DP obj = new DP();
        int[] wt = { 1, 3, 4, 5 };
        int[] val = { 1, 4, 5, 7 };
        int W = 7;
        int n = wt.length;

        System.out.println("");

    }
}
