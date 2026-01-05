import java.util.ArrayList;
import java.util.List;

public class FindAnagrams {
    /**
     * Platform: LeetCode
     * Problem: Find All Anagrams in a String
     * Link: https://leetcode.com/problems/find-all-anagrams-in-a-string/
     */

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int n = s.length();
        int m = p.length();
        if(m > n) return ans;

        int parr[] = new int[26];
        int sarr[] = new int[26];

        for(int i = 0; i < m; i++){
            char c = p.charAt(i);
            parr[c - 'a']++;
        }

        for(int i = 0; i < m; i++){
            char c = s.charAt(i);
            sarr[c - 'a']++;
        }

        if(isAnagram(sarr, parr)){
            ans.add(0);
        }

        for(int i = m; i < n; i++){
            char c = s.charAt(i);
            sarr[c - 'a']++;
            sarr[s.charAt(i - m) - 'a']--;
            if(isAnagram(sarr, parr)){
                ans.add(i - m + 1);
            }
        }

        return ans;
    }

    private boolean isAnagram(int sarr[], int parr[]){
        for(int i = 0; i < 26; i++){
            if(sarr[i] != parr[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {

    }
}
