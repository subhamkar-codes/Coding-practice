import java.util.HashSet;
import java.util.Scanner;

class Solution202 {
    public boolean isHappy(int n) {
        HashSet<Integer> hs = new HashSet<>();
        int modL = 0;
        while ((n != 1)){
        int temp = n;
             int sum = 0;
          while(temp > 0){
              modL = temp % 10;
              temp = temp / 10;
              sum += modL*modL;
          }
          n = sum;
          if (!hs.contains(n)){
          hs.add(n);
          }else{
              return false;
          }
        }
        if (n == 1){
            return true;
        }
        else {
            return false;
        }
    }
}

public class P0202_HappyNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Solution202 sol = new Solution202();

        boolean result = sol.isHappy(n);

        System.out.println(result);

        sc.close();
    }
}