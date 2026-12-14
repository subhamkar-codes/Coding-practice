import java.util.Scanner;

class Solution191 {

    public int hammingWeight(int n) {
        int counter = 0;
        int [] arr = new int [32];
        int l = 31;
        int modL = 0;
        while (n!=0){
            modL = n & 1;
            n = n >>> 1;
            if (modL == 1){
                counter++;
            }
        }
//        for (int i = 0; i < 32; i++) {
//            modL = n & 1;
//            n = n >>> 1;
//            if (modL == 1){
//                counter++;
//            }
//          arr[l]= modL;
//            l--;
//        }
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == 1){
//                counter++;
//            }
//        }

        return counter;
    }
}

public class P0191_NumberOf1Bits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long input = sc.nextLong();
        int n = (int) input;

        Solution191 sol = new Solution191();

        int result = sol.hammingWeight(n);

        System.out.println(result);

        sc.close();
    }
}