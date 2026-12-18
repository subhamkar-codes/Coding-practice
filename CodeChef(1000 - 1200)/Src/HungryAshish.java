import java.util.Scanner;

public class HungryAshish {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = sc.nextInt();

            if (x >= y){
                System.out.println("Pizza");
            } else if (x >= z) {
                System.out.println("Burger");
            }else{
                System.out.println("Nothing");
            }

        }
    }
}
