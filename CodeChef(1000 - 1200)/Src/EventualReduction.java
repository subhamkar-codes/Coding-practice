import java.util.Scanner;

public class EventualReduction {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
       for (int i = 0; i < t; i++) {
           int n = sc.nextInt();
           String s = sc.next();
           int[] count = new int[26];
            if (n % 2 != 0){
                System.out.println("NO");
            }
            else {
                for (int j = 0; j < s.length(); j++) {
                    count[s.charAt(j)- 'a']++;
                }
                boolean flag = true;
                for (int j = 0; j < count.length; j++) {
                    if (count[j] % 2 != 0 ){
                        flag = false;
                        break;
                    }
                }
                if (flag){
                    System.out.println("YES");
                }
                else {
                    System.out.println("NO");
                }
            }
       }

    }
}
