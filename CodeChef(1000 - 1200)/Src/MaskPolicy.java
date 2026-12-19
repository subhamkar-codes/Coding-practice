import java.util.Scanner;

public class MaskPolicy {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int a = sc.nextInt();
            System.out.println(Math.min(n-a,a));
        }
    }
}
