
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long[] left = new long[n];
        long[] right = new long[n];

        left[0] = nums[0];
        right[n - 1] = nums[n - 1];

        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] + nums[i];
        }

        for (int j = n - 2; j >= 0; j--) {
            right[j] = right[j + 1] + nums[j];
        }

        long ans = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++) {

            long leftAvg = left[i] / (i + 1);

            long rightAvg = (i == n - 1) ? 0 : right[i + 1] / (n - i - 1);

            long avg = Math.abs(leftAvg - rightAvg);

            if (avg < ans) {
                ans = avg;
                index = i;
            }
        }

        return index;
    }
}
