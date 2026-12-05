import java.util.Scanner;

public class BreakTheStick {
     public static void main(String[] args) {
         extracted();
     }

    private static void extracted() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            if (n%2 == 1 && x% 2 == 0){
                System.out.println("NO");
            }
            else {
                System.out.println("YES");
            }
        }
    }
}
