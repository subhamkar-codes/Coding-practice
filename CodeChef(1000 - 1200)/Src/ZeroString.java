import java.util.Scanner;

public class ZeroString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int count0 = 0;
            int count1 = 0;
            int n = sc.nextInt();
            String s = sc.next();
            for (int j = 0; j < n; j++) {
             if (s.charAt(j) == '0'){
                 count0++;
             }
             else {
                 count1++;
             }
            }
            System.out.println(Math.min(count1,count0+1));
        }
    }
}
