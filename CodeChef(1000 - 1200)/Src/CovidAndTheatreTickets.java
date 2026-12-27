import java.util.Scanner;

public class CovidAndTheatreTickets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int maxRow = (n+1)/2;
            int maxColumn = (m+1)/2;
            System.out.println(maxColumn*maxRow);
        }
    }
}
