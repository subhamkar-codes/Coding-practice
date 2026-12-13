import java.util.*;

import java.util.Arrays;

class Solution4141 {
    public int longestSubsequence(int[] nums) {

        int maxLength = 1;
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);

        int minValue = nums[0];
        int maxValue = nums[0];

        for (int num : nums) {
            minValue = Math.min(minValue, num);
            maxValue = Math.max(maxValue, num);
        }

        int limit = maxValue - minValue;


        boolean[] isPrime = new boolean[limit + 1];
        Arrays.fill(isPrime, true);

        if (limit >= 0) isPrime[0] = false;
        if (limit >= 1) isPrime[1] = false;

        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {

                int value = Math.abs(nums[i] - nums[j]);

                if (isPrime[value]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            maxLength = Math.max(maxLength, dp[i]);
        }

        return maxLength;
    }
}

public class P4141_LongestSubsequenceWithPrimeDifferencesII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution4141 sol = new Solution4141();
        System.out.println(sol.longestSubsequence(nums));

        sc.close();
    }
}