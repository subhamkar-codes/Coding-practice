import java.util.Scanner;

public class RecentContestProblems {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
            while (t-- > 0) {
                int n = sc.nextInt();
                int start38Count = 0;

                for (int i = 0; i < n; i++) {
                    String code = sc.next();
                    if (code.equals("START38")) {
                        start38Count++;
                    }
                }

                int ltime108Count = n - start38Count;
                System.out.println(start38Count + " " + ltime108Count);
            }
        }
    }

