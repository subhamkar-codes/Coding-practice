import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GroupAssignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int j = 0; j < arr.length; j++) {
                arr[j] = sc.nextInt();
            }
            //Freq array Approach
            int freq[] = new int[n + 1];
            for (int j = 0; j < arr.length; j++) {
                freq[arr[j]]++;
            }

            boolean isPossible = true;

            for (int j = 0; j < freq.length; j++) {
                if (freq[j] > 0 && freq[j] % j != 0) {
                    isPossible = false;
                    break;

                }
            }

            if (isPossible) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }

            //HashMap Approach
            HashMap<Integer, Integer> hm = new HashMap<>();

            for (int j = 0; j < arr.length; j++) {
                hm.put(arr[j],hm.getOrDefault(arr[j], 0)+1);
            }

            boolean isPossibleHashMap = true;
            for (Map.Entry<Integer, Integer> entry : hm.entrySet()){
                if (entry.getKey() > 0 && entry.getValue() % entry.getKey() != 0){
                    isPossibleHashMap = false;
                    break;
                }
            }
            if (isPossibleHashMap) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}
