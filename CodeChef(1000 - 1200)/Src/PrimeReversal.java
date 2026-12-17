import java.util.Scanner;

public class PrimeReversal {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            String a = sc.next();
            String b = sc.next();

            int countA = 0;
            int countB = 0;

            for (int j = 0; j < n; j++) {
                if (a.charAt(j) == '1'){
                    countA++;
                }
                if (b.charAt(j) == '1'){
                    countB++;
                }
            }
            if (countA != countB){
                System.out.println("NO");
            }
            else{
                System.out.println("YES");
            }

        }
    }
}
