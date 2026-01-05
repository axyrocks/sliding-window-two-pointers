import java.util.Arrays;

public class CountPairsWithDiffK {
    /**
     * Platform: GeeksforGeeks
     * Problem: Count Distinct Pairs With Difference K
     * Link: https://www.geeksforgeeks.org/problems/count-distinct-pairs-with-difference-k1233/1
     */

    public int TotalPairs(int[] arr, int k) {
        int n = arr.length;
        Arrays.sort(arr);
        int l = 0, h = 1;
        int count = 0;
        while(l < n && h < n){
            int diff = arr[h] - arr[l];
            if(diff == k){
                count++;
                int left = l+1;
                while(left < h && arr[left] == arr[left-1]){
                    left++;
                }
                int right = h+1;
                while(right < n && arr[right] == arr[right-1]){
                    right++;
                }
                l = left;
                h = right;
            }else if(diff < k){
                h++;
            }else{
                l++;
            }
            if(l == h){
                h++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

    }
}
