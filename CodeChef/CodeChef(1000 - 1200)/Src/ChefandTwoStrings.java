import java.util.Locale;
import java.util.Scanner;

public class ChefandTwoStrings {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            String s1 = sc.next();
            String s2 = sc.next();

            int min = 0;
            int max = 0;
            for (int j = 0; j < s1.length() ; j++) {

                char a = s1.charAt(j);
                char b = s2.charAt(j);
                if (a != b && (a != '?' && b != '?')){
                        min++;
                        max++;
                } else if (a == '?' || b == '?') {
                    max++;
                }
            }
            System.out.println(min+" "+max);
        }
    }
}
