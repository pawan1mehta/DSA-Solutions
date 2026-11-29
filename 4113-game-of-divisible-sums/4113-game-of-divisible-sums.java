class Solution {
    private long[][] memo;

    private long maxDifference(int idx, int turn, int[] nums) {
        int n = nums.length;

        if(idx >= nums.length) {
            return 0;
        }

        if(memo[idx][turn] != -1) {
            return memo[idx][turn];
        }

        if(turn == 0) {
            long opt1 = 0, opt2 = Integer.MIN_VALUE;
            
            if(nums[idx]%3 == 0) {
                opt1 = nums[idx] + maxDifference(idx + 1, 1, nums);
            } else {
                opt1 = nums[idx] + maxDifference(idx + 1, 0, nums);
            }

            if(idx + 1 < n) {
                if((nums[idx] + nums[idx + 1])%3 == 0) {
                    opt2 = (nums[idx] + nums[idx + 1]) + maxDifference(idx + 2, 1, nums);
                } else {
                    opt2 = (nums[idx] + nums[idx + 1]) + maxDifference(idx + 2, 0, nums);
                }
            }
            
            return memo[idx][turn] = Math.max(opt1, opt2);
        } else {
            long opt1 = 0, opt2 = Integer.MAX_VALUE;
            
            if(nums[idx]%3 == 0) {
                opt1 = maxDifference(idx + 1, 0, nums) - nums[idx];
            } else {
                opt1 = maxDifference(idx + 1, 1, nums) - nums[idx];
            }

            if(idx + 1 < n) {
                if((nums[idx] + nums[idx + 1])%3 == 0) {
                    opt2 = maxDifference(idx + 2, 0, nums) - (nums[idx] + nums[idx + 1]);
                } else {
                    opt2 = maxDifference(idx + 2, 1, nums) - (nums[idx] + nums[idx + 1]);
                }
            }
            
            return memo[idx][turn] = Math.min(opt1, opt2);
        }
    }

    public long maxDifference(int[] nums) {
        int n = nums.length;

        memo = new long[n][2];
        for(int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
        }

        return maxDifference(0, 0, nums); 
    }
}