import java.util.Scanner;

public class AirlineRestrictions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i <t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt();
            int e = sc.nextInt();
            if ((b+c <= d && a <= e) ||
                    (a+c <= d && b <= e) ||
                    (a+b <= d && c <= e)) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }

        }
    }
}
