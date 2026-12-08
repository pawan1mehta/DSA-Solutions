class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] leftSum = new long[n];
        long[] rightSum = new long[n];

        leftSum[0] = nums[0];
        for(int i = 1; i < n; i++) {
            leftSum[i] = leftSum[i - 1] + nums[i];
        }

        rightSum[n - 1] = nums[n - 1];
        for(int i = n - 2; i >= 0; i--) {
            rightSum[i] = rightSum[i + 1] + nums[i];
        }

        int idx = -1;
        long minDiff = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            long lSum = leftSum[i] / (i + 1);
            long rSum = (i + 1 < n ? rightSum[i + 1] / (n - i - 1) : 0);
            long diff = Math.abs(lSum - rSum);
            if(minDiff > diff) {
                minDiff = diff;
                idx = i;
            }
        }

        return idx;
    }
}