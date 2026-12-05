
import java.util.Scanner;

class Solution136 {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int i = 0; i < nums.length ; i++) {
            result ^= nums[i];

        }
        return result;
    }
}

public class P0136_SingleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution136 sol = new Solution136();
        int result = sol.singleNumber(nums);

        System.out.println("Single Number: " + result);

        sc.close();
    }
}
