import java.util.Scanner;

class Solution169 {
    public int majorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;
        for (int i = 0; i < nums.length; i++) {
            if (count == 0){
                candidate = nums[i];
            }
            if (nums[i] == candidate ){
                count++;
            }
            else {
                count--;
            }
        }

        return candidate;
    }
}

public class P0169_MajorityElement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution169 sol = new Solution169();

        int result = sol.majorityElement(nums);

        System.out.println("Majority Element: " + result);

        sc.close();
    }
}