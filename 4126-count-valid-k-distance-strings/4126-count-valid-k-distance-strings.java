class Solution {
    public int countValidStrings(int n, int k) {
        int MOD = 1_000_000_007;

        long[] count = new long[n];
        Arrays.fill(count, -1);
        
        for(int i = 0; i < (n - k); i++) {
            if(count[i] == -1) {
                count[i] = 26;
            }
            long c = count[i];
            if(c == 25) {
                count[i + k] = 25;
            } else {
                count[i + k] = c - 1;
            }
        }
        for(int i = 0; i < n; i++) {
            if(count[i] == -1) {
                count[i] = 26;
            }
        }

        long res = 1;
        for(long c : count) {
            res = (c * res) % MOD;
        }

        return (int)res;
    }
}
/*

    lhadnsedfjahsdkjfn
    |     |

    n = 3
    0 1 2
    | 25 
    26


    n = 3, k = 2

    0 1 2 (n - k = 1)
    26      25      25          
    a-z     b-z     a,c-z       




 */