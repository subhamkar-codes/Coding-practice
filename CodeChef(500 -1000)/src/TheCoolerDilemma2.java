import java.util.Scanner;

public class TheCoolerDilemma2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            if (x == y || x > y){
                System.out.println(0);
            }
            else {
                System.out.println((y-1)/x);
            }
        }
    }
}
