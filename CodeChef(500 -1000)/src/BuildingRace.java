import java.util.Scanner;

public class BuildingRace {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            double chefTime = (double) a/x;
            double chefinaTime = (double) b /y;
            if (chefTime < chefinaTime){
                System.out.println("Chef");
            } else if (chefinaTime < chefTime) {
                System.out.println("Chefina");
            }
            else {
                System.out.println("Both");
            }

        }
    }
}
