import java.util.Arrays;

public class CheckPairWithGivenSum {
    /**
     * Platform: GeeksforGeeks
     * Problem: Key Pair
     * Link: https://www.geeksforgeeks.org/problems/key-pair5616/1
     */

    boolean twoSum(int arr[], int target) {
        Arrays.sort(arr);

        int l = 0, h = arr.length-1;

        while(l < h){
            int sum = arr[l] + arr[h];
            if(sum == target) return true;
            if(sum > target) h--;
            else l++;
        }
        return false;
    }

    public static void main(String[] args) {

    }
}
