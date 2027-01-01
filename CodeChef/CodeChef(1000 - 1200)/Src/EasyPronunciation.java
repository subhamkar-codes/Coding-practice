
import java.util.Scanner;

class EasyPronunciation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int N = sc.nextInt();
            String S = sc.next();

            int count = 0;
            boolean hard = false;

            for (int i = 0; i < N; i++) {

                char ch = S.charAt(i);

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    count = 0;

                }
                else{
                    count++;
                }
                if (count >= 4){
                    hard = true;
                    break;
                }

            }

            if (hard == false){
                System.out.println("Yes");
            }
            else {
                System.out.println("No");
            }
        }

        sc.close();
    }
}
