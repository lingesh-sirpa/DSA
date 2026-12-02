class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs[0].length();
        int ans = 0;
        for(int i = 0; i < n; i++){
            int prev = 0;
            for(int j = 1; j < strs.length; j++){
                if(strs[prev].charAt(i) > strs[j].charAt(i)){
                    ans++;
                    break;
                }
                prev = j;
            }
        }

        return ans;
    }
}
