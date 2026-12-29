import java.util.Scanner;

public class MagicianVersusChef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int s = sc.nextInt();
            int coinPosition = x;
            for (int j = 0; j < s; j++) {
                int a = sc.nextInt();
                int b = sc.nextInt();
                if (a == coinPosition){
                    coinPosition = b;
                }
                else if(b == coinPosition){
                    coinPosition = a;
                }
            }
            System.out.println(coinPosition);
        }
    }
}
