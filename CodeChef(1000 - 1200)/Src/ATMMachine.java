import java.util.Scanner;

public class ATMMachine {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i <t; i++) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            for (int j = 0; j < n; j++) {
                int a = sc.nextInt();
                if ((k-a) < 0){
                    System.out.print(0);
                }
                else {
                    System.out.print(1);
                    k -= a;
                }
            }
                System.out.println();

        }
    }
}
