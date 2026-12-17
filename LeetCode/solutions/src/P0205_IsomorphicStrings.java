import java.util.HashMap;
import java.util.Scanner;

class Solution205 {

    public boolean isIsomorphic(String s, String t) {

        HashMap <Character , Character> forward = new HashMap<>();
        HashMap <Character , Character> reverse = new HashMap<>();

        if (s.length() != t.length()){
            return false;
        }
        else {
            for (int i = 0; i < s.length(); i++) {
                if (forward.containsKey(s.charAt(i))){
                    if (forward.get(s.charAt(i)) != t.charAt(i)){
                        return false;
                    }

                } else{
                    forward.put(s.charAt(i),t.charAt(i));
                }

                if (reverse.containsKey(t.charAt(i))){
                    if (reverse.get(t.charAt(i))!=s.charAt(i)){
                        return false;
                    }

                } else {
                    reverse.put(t.charAt(i),s.charAt(i));
                }

            }
        }


        return true;
    }
}

public class P0205_IsomorphicStrings {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        String t = sc.next();

        Solution205 solution = new Solution205();

        boolean result = solution.isIsomorphic(s, t);

        System.out.println(result);

        sc.close();
    }
}