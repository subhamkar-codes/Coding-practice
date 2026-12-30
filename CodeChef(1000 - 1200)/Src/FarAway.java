import java.util.Scanner;

public class FarAway {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int [] arr = new int [n];
            for (int j = 0; j < arr.length; j++) {
                arr[j] = sc.nextInt();
            }
            long result = 0;
            for (int j = 0; j < arr.length; j++) {
                result += Math.max(Math.abs(arr[j] - 1), Math.abs(m - arr[j]));
            }
            System.out.println(result);

        }
    }
}
