
import java.util.Scanner;

class Solution1796 {
    public int secondHighest(String s) {
         int largest = -1;
         int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))){
                int digit = s.charAt(i) - '0';
                if (digit > largest){
                    secondLargest = largest;
                    largest = digit;
                } else if (digit > secondLargest && digit != largest ) {
                    secondLargest = digit;
                }
            }
        }
        return secondLargest;
    }
}

public class P1796_SecondLargestDigitInAString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        Solution1796 solution = new Solution1796();
        int result = solution.secondHighest(s);

        System.out.println("Second largest digit: " + result);

        sc.close();
    }
}
