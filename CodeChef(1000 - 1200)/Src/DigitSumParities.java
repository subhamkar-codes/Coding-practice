import java.util.Scanner;

public class DigitSumParities {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int m = n + 1;
            int sumN = 0;
            int sumM = 0;
            int result = n;
            while (n > 0){
                sumN += n % 10;
                n /= 10;
            }
            while (m > 0){
                sumM += m % 10;
                m /= 10;
            }
            if (sumN % 2 == sumM % 2){
                System.out.println(result+ 2);
            }
            else System.out.println(++result);
        }
    }
}
