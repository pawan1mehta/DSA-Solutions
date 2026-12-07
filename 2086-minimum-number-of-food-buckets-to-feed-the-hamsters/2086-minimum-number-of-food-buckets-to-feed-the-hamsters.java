class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int buckets = 0;
        int idx = 0;

        while(idx < n) {
            if(hamsters.charAt(idx) == '.') {
                idx++;
                continue;
            }

            if(idx + 2 < n 
                && hamsters.charAt(idx + 1) == '.'
                && hamsters.charAt(idx + 2) == 'H') {
                idx = idx + 3;
                buckets++;
            } else {
                char left = (idx == 0 ? '#' : hamsters.charAt(idx - 1));
                char right = (idx + 1 < n ? hamsters.charAt(idx + 1) : '#');
                buckets++;
                if(left == '.' || right == '.') {
                    idx++;
                } else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}