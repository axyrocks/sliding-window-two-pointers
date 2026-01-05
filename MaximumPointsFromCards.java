public class MaximumPointsFromCards {
    /**
     * Platform: LeetCode
     * Problem: Maximum Points You Can Obtain From Cards
     * Link: https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
     */

    public int maxScore(int[] cards, int k) {
        int n = cards.length;
        int max = 0;
        int sum = 0;
        int rightIndex = n-1;
        for(int i = 0; i < k; i++){
            sum+=cards[i];
        }

        max = Math.max(max, sum);

        for(int i = k-1; i>=0; i--){
            sum-=cards[i];
            sum+=cards[rightIndex];
            rightIndex-=1;
            max = Math.max(max, sum);
        }

        return max;
    }

    public static void main(String[] args) {

    }
}
