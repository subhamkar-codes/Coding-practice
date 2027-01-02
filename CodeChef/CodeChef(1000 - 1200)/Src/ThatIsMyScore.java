import java.util.Scanner;

public class ThatIsMyScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
             int n = sc.nextInt();
             int [] arr = new int [8];
            for (int j = 0; j < n; j++) {
                int p = sc.nextInt();
                int s = sc.nextInt();
                if (p <= 8 && s > arr[p - 1]) {
                   arr[p - 1] = s;
                }
            }
            int sum = 0;
            for (int j = 0; j < arr.length; j++) {
                sum += arr[j];
            }
            System.out.println(sum);
        }
    }
}
