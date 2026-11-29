import java.util.Scanner;

public class ChefAndRaces {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int count = 0;
            int x = sc.nextInt();
            int y = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (x != a && x != b) count++;
            if (y != a && y != b) count++;
            System.out.println(count);
        }
    }
}
