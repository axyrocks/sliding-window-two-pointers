public class PairWithGivenSum {
    /**
     * Platform: GeeksforGeeks
     * Problem: Pair With Given Sum in a Sorted Array
     * Link: https://www.geeksforgeeks.org/problems/pair-with-given-sum-in-a-sorted-array4940/1
     */

    int countPairs(int arr[], int target) {
        int l = 0, h = arr.length-1;
        int count = 0;
        int n = arr.length;
        while(l < h){
            int sum = arr[l] + arr[h];
            if(sum == target) {
                if(arr[l] == arr[h]){
                    int len = h - l + 1;
                    count+= (len * (len - 1)) / 2;
                    break;
                }else{
                    int countA = 1;
                    int countB = 1;
                    int left = l+1;
                    int right = h-1;
                    while(left < h && arr[left] == arr[left-1]){
                        left++;
                        countA++;
                    }

                    while(right > l && arr[right] == arr[right+1]){
                        right--;
                        countB++;
                    }

                    count+= countA * countB;
                    l = left;
                    h = right;
                }
            }else if(sum > target){
                h--;
            }else{
                l++;
            }
        }
        return count;
    }

    public static void main(String[] args) {

    }
}
