import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

class Solution4139 {
    public int longestSubsequence(int[] nums) {
        int maxLength = 1;
        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                int gap = i - j;
                boolean isPrime = gap > 1;

                for (int d = 2; d * d <= gap; d++) {
                    if (gap % d == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                    maxLength = Math.max(maxLength, dp[i]);
                }

            }
        }

        return maxLength;
    }
}

public class P4139_LongestSubsequenceWithPrimeDifferencesI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution4139 sol = new Solution4139();
        int result = sol.longestSubsequence(nums);

        System.out.println("Longest Good Subsequence Length: " + result);

        sc.close();
    }
}