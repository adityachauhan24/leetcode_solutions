class Solution {
    public int maxScore(int[] card, int k) {
        int n = card.length;
        int total = 0;

        for (int x : card) {
            total += x;
        }

        if (k == n) return total;
        if (k == 0) return 0;

        int windowSize = n - k;
        int windowSum = 0;

        for (int i = 0; i < windowSize; i++) {
            windowSum += card[i];
        }

        int maxWindowSum = total-windowSum;

        for (int i = windowSize; i < n; i++) {
            windowSum += card[i] - card[i - windowSize];
            maxWindowSum = Math.max(maxWindowSum, total-windowSum);
        }

        return maxWindowSum;
    }
}