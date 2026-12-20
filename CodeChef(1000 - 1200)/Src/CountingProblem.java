import java.util.Scanner;

public class CountingProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int countEven= 0;
            int countOdd = 0;
            int n = sc.nextInt();
            int [] arr = new int[n];
            for (int j = 0; j < arr.length; j++) {
                arr[j] = sc.nextInt();
            }
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] % 2 == 0){
                    countEven ++;
                }else{
                    countOdd ++;
                }
            }
            if (countOdd >= 2 && countOdd % 2 ==0){
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
    }
}
