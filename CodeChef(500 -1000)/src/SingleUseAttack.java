import java.util.Scanner;

public class SingleUseAttack {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int h = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            int left = h - y;
            if (left<=0){
                System.out.println(1);
            }else {
                int ct = (left + x -1)/x;
                System.out.println(ct + 1);
            }
        }
    }
}
