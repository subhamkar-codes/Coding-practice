import java.util.Scanner;

public class EndlessAppetizers {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {

        int x = sc.nextInt();
        int y = sc.nextInt();
        int r = sc.nextInt();
        int xtra = r/30;

            System.out.println((x+xtra+(y-1))/y);
        }
    }
}
