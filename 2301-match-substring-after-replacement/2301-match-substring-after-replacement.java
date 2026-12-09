class Solution {

    private boolean solve(int i, int j, String s, String sub, Map<Character, Set<Character>> mp) {
        if(j == sub.length()) {
            return true;
        }
        if(i == s.length()) {
            return false;
        }

        if(s.charAt(i) == sub.charAt(j)) {
            return solve(i + 1, j + 1, s, sub, mp);
        }

        if(mp.containsKey(sub.charAt(j)) && mp.get(sub.charAt(j)).contains(s.charAt(i))) {
            return solve(i + 1, j + 1, s, sub, mp);
        } else {
            return solve(i + 1, 0, s, sub, mp);
        }
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        Map<Character, Set<Character>> mp = new HashMap<>();

        for(char[] ch : mappings) {
            char key = ch[0];
            char val = ch[1];
            mp.putIfAbsent(key, new HashSet<>());
            mp.get(key).add(val);
        }

        for(int i = 0; i <= n - m; i++) {
            boolean res = true;
            for(int j = 0, idx = i; j < m; j++, idx++) {
                if(!(s.charAt(idx) == sub.charAt(j)  ||
                       (mp.containsKey(sub.charAt(j)) 
                            && mp.get(sub.charAt(j)).contains(s.charAt(idx))))) {
                    res = false;
                    break;
                }
            }
            if(res) {
                return true;
            }
        }

        return false;
    }
}