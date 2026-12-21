import java.util.Locale;
import java.util.Scanner;

public class TanuAndHeadBob {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            String s = sc.next();
                s = s.toLowerCase();
            int countI = 0;
            int coutnY = 0;
            for (int j = 0; j < n; j++) {
                if (s.charAt(j) == 'i'){
                    countI++;
                    break;
                }
                else if (s.charAt(j) == 'y'){
                   coutnY++;
                }
            }
            if (countI > 0){
                System.out.println("INDIAN");
            } else if (coutnY > 0) {
                System.out.println("NOT INDIAN");
            }else {
                System.out.println("NOT SURE");
            }

        }
    }
}
