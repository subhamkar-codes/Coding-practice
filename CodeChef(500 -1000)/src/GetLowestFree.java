import java.util.Scanner;

public class GetLowestFree {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {

            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int lowest = Math.min(a, Math.min(b,c));
        System.out.println((a+b+c)-lowest);
        }
    }
}
