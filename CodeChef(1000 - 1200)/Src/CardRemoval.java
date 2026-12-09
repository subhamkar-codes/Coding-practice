import java.util.Scanner;

public class CardRemoval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int [] arr = new int [n];
            int [] count = new int [11];
            for (int j = 0; j < n; j++) {
                int a = sc.nextInt();
                arr[j]=a;
                count[a]++;
            }
            int max = count[0];
            for (int j = 0; j < count.length; j++) {
                if (max<count[j]){
                    max = count[j];
                }
            }
            System.out.println(n - max);
        }
    }
}
