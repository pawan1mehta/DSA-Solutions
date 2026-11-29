class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;

        Map<Integer, Integer> maxRun = new HashMap<>();

        int streak = 1;
        for(int i = 1; i <= n; i++) {
            if(i < n && nums[i] == nums[i - 1]) {
                streak++;
                continue;
            }
            
            int start = i - streak;
            int end = i - 1;
            streak = 1;

            if(end == 0 || start == n - 1) {
                continue;
            }

            int val = nums[end];
            maxRun.put(val, Math.max(maxRun.getOrDefault(val, 0), end - start + 1));
        }

        long best = Long.MAX_VALUE;
        for(Map.Entry<Integer, Integer> mp : maxRun.entrySet()) {
            best = Math.min(best, (long) mp.getKey() * (n - mp.getValue()));
        }
        
        return best;
    }
}