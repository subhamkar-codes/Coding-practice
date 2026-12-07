import java.util.Scanner;

public class BearAndCandies123 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int limak = 0;
            int bob = 0;
            int candies = 1;
            while (true){
                if (candies % 2 == 0){
                    if (bob + candies <= b){
                        bob += candies;
                    }
                    else {
                        System.out.println("LIMAK");
                        break;
                    }
                }
                else {
                    if (limak + candies <= a){
                        limak += candies;
                    }
                    else{
                        System.out.println("BOB");
                        break;
                    }
                }
                candies++;
            }
        }
    }
}
