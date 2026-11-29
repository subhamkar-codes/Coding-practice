import java.util.Scanner;

public class PossibleVictory {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int o = sc.nextInt();
        int c = sc.nextInt();
        int max = 20 - o;
        if ((((max*6)*6)+c) > r){
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}
