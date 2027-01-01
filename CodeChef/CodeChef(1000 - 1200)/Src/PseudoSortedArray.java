import java.util.Scanner;

public class PseudoSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int [] arr = new int [n];
            for (int j = 0; j < arr.length; j++) {
                arr[j] = sc.nextInt();
            }
            int counter = 0;
            int index = -1;
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]){
                   counter++;
                   index = j;
                }
            }
            if (counter == 0) {
                System.out.println("Yes");
            }
            else if (counter > 1) {
                System.out.println("No");
            }
            else {
                if ((index == 0 || arr[index - 1] <= arr[index + 1]) &&
                        (index + 2 == n || arr[index] <= arr[index + 2])) {
                    System.out.println("Yes");
                } else {
                    System.out.println("No");
                }
            }
        }
    }
}
