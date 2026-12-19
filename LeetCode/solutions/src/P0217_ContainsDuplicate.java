import java.util.HashSet;
import java.util.Scanner;

class Solution217 {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if ( !hs.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}

public class P0217_ContainsDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution217 solution = new Solution217();
        System.out.println(solution.containsDuplicate(nums));

        sc.close();
    }
}