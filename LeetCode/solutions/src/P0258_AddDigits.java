import java.util.Scanner;

class Solution258 {
    public int addDigits(int num) {
        int result = num;
        if (num == 0) {
            return 0;
        }
        else if (num % 9 == 0){
            return 9;
        }else {
            result = num % 9;
        }
        return result;
    }
}

public class P0258_AddDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        Solution258 solution = new Solution258();
        int result = solution.addDigits(num);

        System.out.println("Result: " + result);

        sc.close();
    }
}