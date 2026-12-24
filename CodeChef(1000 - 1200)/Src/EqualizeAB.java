import java.util.Scanner;

public class EqualizeAB {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = sc.nextInt();
            if (a == b){
                System.out.println("Yes");
            }
            else {
                if (Math.abs(a-b) % (2*x) == 0){

                    System.out.println("Yes");

                }
                else{
                    System.out.println("No");
                }
            }
        }
   }
}
