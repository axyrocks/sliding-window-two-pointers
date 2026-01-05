import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountNiceSubarray {
    /**
     * Platform: LeetCode
     * Problem: Count Number of Nice Subarrays
     * Link: https://leetcode.com/problems/count-number-of-nice-subarrays/
     */

    public int numberOfSubarrays1(int[] nums, int k) {
        int n = nums.length;

        for(int i = 0; i < n; i++){
            if(nums[i] % 2 == 1){
                nums[i] = 1;
            }else{
                nums[i] = 0;
            }
        }

        int ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int sum = 0;

        for(int i = 0; i < n; i++){
            sum+= nums[i];
            if(map.containsKey(sum - k)){
                ans+= map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return ans;
    }

    // Approach 2 (Sliding Window)

    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        int ans = 0;
        List<Integer> oddIndex = new ArrayList<>();
        oddIndex.add(-1);
        for(int i = 0; i < n; i++){
            if(nums[i] % 2 == 1){
                oddIndex.add(i);
            }
        }
        oddIndex.add(n);

        for(int i = 1; i + k < oddIndex.size(); i++){
            int leftChoices = oddIndex.get(i) - oddIndex.get(i-1);
            int rightChoices = oddIndex.get(i + k) - oddIndex.get(i + k - 1);
            ans+= leftChoices * rightChoices;
        }
        return ans;
    }

    public static void main(String[] args) {

    }
}
