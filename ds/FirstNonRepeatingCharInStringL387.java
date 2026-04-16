package ds;

import java.util.HashMap;
import java.util.Map;

// https://leetcode.com/problems/first-unique-character-in-a-string/description/
public class FirstNonRepeatingCharInStringL387 {

    public static int firstUniqChar(String s) {
        Map<Character, Integer> charCountMap = new HashMap<>();
        for (char c: s.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        for(char c: s.toCharArray()) {
            if (charCountMap.get(c) == 1) {
                return s.indexOf(c);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String s = "aabb";
        System.out.println("First Unique Character: " + firstUniqChar(s)); // Output: 0
    }
}
