import java.util.Scanner;

class Solution231 {
    public boolean isPowerOfTwo(int n) {
        if (n <= 0){
            return false;
        }else {
            if ((n & (n - 1)) == 0) {
                return true;
            }
            return false;
        }
    }
}

public class P0231_PowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Solution231 sol = new Solution231();
        System.out.println(sol.isPowerOfTwo(n));

        sc.close();
    }
}