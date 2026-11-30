import java.util.Scanner;

public class BinaryBattles {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            int round = 0;
            while (n > 1){
                n /= 2;
                round++;
            }
            int totalTime = (round * a) + ((round -1)*b);
            System.out.println(totalTime);
        }
    }
}
