import java.util.Scanner;

class Solution263 {
    public boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        } else if (n == 1) {
            return true;
        } else {
            while (n != 1) {
                if (n % 2 == 0) {
                    n /= 2;
                    if (n == 1) {
                        return true;
                    }
                }
                if (n % 3 == 0) {
                    n /= 3;
                    if (n == 1) {
                        return true;
                    }
                }
                if (n % 5 == 0) {
                    n /= 5;
                    if (n == 1) {
                        return true;
                    }
                }
                if ((n % 2 != 0) && (n % 3 != 0) && (n % 5 != 0)) {
                    return false;
                }
            }
            return true;
        }
    }
}

public class P0263_UglyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        Solution263 solution = new Solution263();
        boolean result = solution.isUgly(n);

        System.out.println("Is Ugly Number: " + result);

        sc.close();
    }
}