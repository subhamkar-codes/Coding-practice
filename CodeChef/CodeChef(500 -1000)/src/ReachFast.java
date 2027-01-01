import java.util.Scanner;

public class ReachFast {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i <t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int k = sc.nextInt();
            int dist = Math.abs(a-b);
            int step = (dist + k-1) / k;
            System.out.println(step);
        }
    }
}
