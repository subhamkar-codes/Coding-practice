import java.util.Scanner;

public class MutatedMinions {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int [] arr = new int [n];
            int count = 0;
            for (int j = 0; j < n; j++) {
                    int ne = sc.nextInt();
                    arr[j] = (ne + k);
            }
            for (int j = 0; j < arr.length; j++) {
                if (arr[j]%7 == 0){
                    count++;
                }

            }
            System.out.println(count);
        }
    }
}
