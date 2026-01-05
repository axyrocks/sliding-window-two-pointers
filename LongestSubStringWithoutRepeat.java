import java.util.HashSet;

public class LongestSubStringWithoutRepeat {
    /**
     * Platform: LeetCode
     * Problem: Longest Substring Without Repeating Characters
     * Link: https://leetcode.com/problems/longest-substring-without-repeating-characters/
     */

    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs = new HashSet<>();
        int n = s.length();
        int ans = 0;
        int j = 0;

        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            if(!hs.contains(c)){
                hs.add(c);
            }else{
                while(s.charAt(j) != c){
                    hs.remove(s.charAt(j));
                    j++;
                }
                j++;
            }

            ans = Math.max(ans, i -j + 1);
        }
        return ans;
    }

    public static void main(String[] args) {

    }
}
