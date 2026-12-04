
import java.util.Scanner;

class Solution125 {
    public boolean isPalindrome(String s) {

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))){
                sb.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        int left = 0;
        int right = sb.length()-1;
        while (left<=right){
            if (sb.charAt(left) !=  sb.charAt(right)){
                return false;
            }
            left ++;
            right --;
        }
        return true;
    }
}

public class P0125_ValidPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        Solution125 sol = new Solution125();

        boolean result = sol.isPalindrome(s);

        System.out.println("Is Palindrome: " + result);

        sc.close();
    }
}
