import java.util.Arrays;
import java.util.Scanner;

class Solution190 {

    public int reverseBits(int n) {
        int [] arr = new int [32];
        Arrays.fill(arr,0);
        int modL = 0;
        int l = 31;
        for (int i = 0; i < 32; i++) {
            modL = n & 1;
            n = n >>> 1;
            arr[l] = modL;
            l--;
        }

        int start = 0;
        int end = 31;
        while (start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        int result = 0;
        for (int i = 0; i < arr.length; i++) {
            result = (result + arr[31-i] * (1 << i));
        }
        return  result;
    }
}

public class P0190_ReverseBits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long input = sc.nextLong();
        int n = (int) input;

        Solution190 sol = new Solution190();

        int result = sol.reverseBits(n);

        System.out.println(Integer.toUnsignedLong(result));

        sc.close();
    }
}