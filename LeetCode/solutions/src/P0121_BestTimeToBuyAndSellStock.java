
import java.util.Scanner;

class Solution121 {
    public int maxProfit(int[] prices) {
        int left = 0;
        int right = 1;
        int maxProfit = 0;
        for (; right < prices.length; right++) {
            if (prices[right]< prices[left]){
                left = right;
            }
            else {
                if ((prices[right]-prices[left]) > maxProfit){
                    maxProfit = (prices[right]-prices[left]);
                }

            }
        }

        return maxProfit;
    }
}

public class P0121_BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] prices = new int[n];

        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        Solution121 sol = new Solution121();

        int result = sol.maxProfit(prices);

        System.out.println("Maximum Profit: " + result);

        sc.close();
    }
}
