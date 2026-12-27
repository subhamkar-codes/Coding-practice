import java.util.*;

import java.util.HashMap;

//class Solution242 {
//    public boolean isAnagram(String s, String t) {
//        HashMap<Character, Integer> map = new HashMap<>();
//
//        if (s.length() != t.length()) {
//            return false;
//        }
//        for (int i = 0; i < s.length(); i++) {
//            char ch = s.charAt(i);
//            map.put(ch, map.getOrDefault(ch, 0) + 1);
//        }
//        for (int i = 0; i < t.length(); i++) {
//            char ch = t.charAt(i);
//
//            if (!map.containsKey(ch)) {
//                return false;
//            } else if (map.get(ch) == 0) {
//                return false;
//            } else {
//                map.put(ch, map.get(ch) - 1);
//            }
//        }
//        for (Integer value : map.values()) {
//            if (value != 0) {
//                return false;
//            }
//        }
//
//        return true;
//    }
//}

import java.util.HashMap;

class Solution242 {
    public boolean isAnagram(String s, String t) {
       if (s.length() != t.length()){
           return false;
       }
       int [] freq = new int [26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for (int count : freq){
            if (count!= 0){
                return false;
            }
        }
        return true;
    }
}

public class P0242_ValidAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String t = sc.nextLine();

        Solution242 solution = new Solution242();
        System.out.println(solution.isAnagram(s, t));

        sc.close();
    }
}