import java.util.Scanner;

public class MinimumNumberOfFlips {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int total = 0;
            for (int j = 0; j < n; j++) {
                int a = sc.nextInt();
                total += a;
            }
            if (n % 2 != 0){
                System.out.println(-1);
            }
            else {
                System.out.println(Math.abs(total)/2);
            }
        }
    }
}
