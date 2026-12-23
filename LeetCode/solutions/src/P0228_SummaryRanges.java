
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Solution228 {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int j = 0;
        int k = 1;
        int i = 0;
        if (nums.length == 0){
            return result;
        }
        else {
            while (k < nums.length) {
                if (nums[k] == nums[j] + 1) {
                    j++;
                    k++;
                } else {
                    if (nums[i] == nums[j]) {
                        result.add(String.valueOf(nums[i]));
                        i = k;
                        j = k;
                        k++;
                    } else {
                        result.add(nums[i] + "->" + nums[j]);
                        i = k;
                        j = k;
                        k++;
                    }

                }
            }
            if (nums[i] == nums[j]) {
                result.add(String.valueOf(nums[i]));

            } else {
                result.add(nums[i] + "->" + nums[j]);
            }
        }
        return result;
    }
}

public class P0228_SummaryRanges {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution228 solution = new Solution228();
        List<String> result = solution.summaryRanges(nums);

        System.out.println(result);

        sc.close();
    }
}
