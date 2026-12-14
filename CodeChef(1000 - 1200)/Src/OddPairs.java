import java.util.Scanner;

public class OddPairs {
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
                int odd = 0;
                int even = 0;
//                if (n % 2 == 1){
//                    odd = (n/2)+1;
//                    even = n/2;
//                }
//                else {
//                    odd = n/2;
//                    even = n/2;
//                }

                odd = n/2 + (n%2);
                even = n/2;

                long ans = ((long) odd *even)*2;
            System.out.println(ans);

        }
    }
}
