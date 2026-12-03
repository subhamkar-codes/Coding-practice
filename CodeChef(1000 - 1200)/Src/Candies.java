import java.util.Scanner;

public class Candies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int [] arr = new int [n*2];


            for (int j = 0; j < 2*n; j++) {
                 arr[j] = sc.nextInt();
            }
                boolean valid = true;
            for (int j = 0; j < 2*n; j++) {
                int count = 0;


                for (int  k= 0; k < 2 * n; k++) {
                    if (arr[k] == arr[j]){
                        count++;
                    }
                }
                if (count >= 3){
                    valid = false;
                    break;
                }
            }
            if (!valid){
                System.out.println("No");
            }
            else {
                System.out.println("Yes");
            }
        }
    }
}
