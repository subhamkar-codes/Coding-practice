
import java.util.Scanner;

class Solution268 {
    public int missingNumber(int[] nums) {
        int result = 0;
        if (nums.length == 0){
            return 0;
        }
        else {
            for (int i = 0; i < nums.length; i++) {
                result ^= nums[i];
                result ^= i;

            }
            result ^= nums.length;
        }
        return result;
    }
}

public class P0268_MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution268 solution = new Solution268();
        int result = solution.missingNumber(nums);

        System.out.println("Missing number: " + result);

        sc.close();
    }
}
