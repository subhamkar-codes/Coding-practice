import java.util.Scanner;

public class ChefDiet {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            boolean flag = true;
            int sum = 0;
            int day = 0;
            for (int j = 0; j < n; j++) {
                int a = sc.nextInt();

                sum += a;
                if (sum < k && day == 0){
                    flag = false;
                    day = j+1;
                } else if (sum >= k) {
                    sum -= k;
                }

            }
            if (flag){
                System.out.println("Yes");
            }
            else {
                System.out.println("No " + day);
            }
        }
    }
}
