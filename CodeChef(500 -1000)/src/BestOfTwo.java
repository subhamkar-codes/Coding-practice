import java.util.Scanner;

public class BestOfTwo {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a1 = sc.nextInt();
            int a2 = sc.nextInt();
            int a3 = sc.nextInt();
            int b1 = sc.nextInt();
            int b2 = sc.nextInt();
            int b3 = sc.nextInt();

            int aHighest = Math.max(a1,Math.max(a2,a3));
            int aSecondHighest = Math.clamp(a1, Math.min(a2, a3), Math.max(a2, a3));

            int bHighest = Math.max(b1,Math.max(b2 , b3));
            int bSecondHighest = Math.clamp(b1, Math.min(b2, b3), Math.max(b2, b3));


            if ((aHighest+aSecondHighest) > (bHighest+ bSecondHighest)){
                System.out.println("Alice");
            } else if ((aHighest+aSecondHighest) < (bHighest+ bSecondHighest)) {
                System.out.println("Bob");
            }
            else {
                System.out.println("Tie");
            }


        }
    }
}
