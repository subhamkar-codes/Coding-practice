import java.util.Scanner;

public class EndSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int p = sc.nextInt();
            int[] arr = new int[p];

            int countLast = 0;
            int l = 0;
            int indexN = 0;

            for (int j = 0; j < arr.length; j++) {
                arr[j] = sc.nextInt();
            }

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == 1) {
                    l = j;
                }

                if (arr[j] == p) {
                    indexN = j;
                    countLast = p - 1 - j;
                }
            }

            if (l > indexN) {
                System.out.println(l + countLast - 1);
            } else {
                System.out.println(l + countLast);
            }
        }

        sc.close();
    }
}