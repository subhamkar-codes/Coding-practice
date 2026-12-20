import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

class Solution219 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!hm.containsKey(nums[i])){
            hm.put(nums[i],i);
            }
            else {
                int previousIndex = hm.get(nums[i]);
                if (Math.abs(previousIndex - i) <= k ){
                    return true;
                }
                else {
                    hm.put(nums[i],i);
                }
            }
        }

        return false;
    }
}

public class P0219_ContainsDuplicateII {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        Solution219 solution = new Solution219();
        System.out.println(solution.containsNearbyDuplicate(nums, k));

        sc.close();
    }
}