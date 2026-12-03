import java.util.Scanner;

public class AdjacentSumParity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int ones = 0;
            int zeros = 0;
            for (int j = 0; j < n; j++) {
                int b = sc.nextInt();
                if (b == 0){
                    zeros++;
                }else {
                    ones++;
                }

            }
            if (ones % 2 == 1) {
                System.out.println("NO");
            }
            else {
                System.out.println("Yes");
            }
        }
    }
}
