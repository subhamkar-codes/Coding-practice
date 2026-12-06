    import java.util.Scanner;

    public class EncodingMessage {
       public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();
            for (int i = 0; i < t; i++) {
                int n = sc.nextInt();
                String s = sc.next();
                StringBuilder sb = new StringBuilder(s);
                for (int j = 0; j+1 < n; j += 2) {
                    char temp = s.charAt(j);
                    sb.setCharAt(j, s.charAt(j+1));
                    sb.setCharAt(j+1,temp);
                }
                for (int j = 0; j < sb.length(); j++) {
                    char ch = sb.charAt(j);
                  ch = (char) ('z'- (ch - 'a'));
                  sb.setCharAt(j,ch);
                }


                System.out.println(sb);
            }
        }
    }
