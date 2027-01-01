import java.util.Scanner;

public class TheLeadGame {
    static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();

            int p1Total = 0;
            int p2Total = 0;
            int maxLead = 0;
            int winner = 0;

            for (int i = 0; i < n; i++) {
                p1Total += sc.nextInt();
                p2Total += sc.nextInt();

                int currentLead = Math.abs(p1Total - p2Total);
                if (currentLead > maxLead) {
                    maxLead = currentLead;
                    winner = (p1Total > p2Total) ? 1 : 2;
                }
            }

            System.out.println(winner + " " + maxLead);

    }
}
