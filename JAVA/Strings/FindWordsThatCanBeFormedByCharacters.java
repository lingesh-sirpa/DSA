class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] freq = new int[26];
        for(int i = 0; i < chars.length(); i++){
            freq[chars.charAt(i) - 'a']++;
        }
        
        int ans = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(String s : words){
            int check = -1;
            for(int i = 0; i < s.length(); i++){
                char ch = s.charAt(i);
                map.put(ch - 'a', map.getOrDefault(ch - 'a', 0) + 1);
            }
            for(int i : map.keySet()){
                if(map.get(i) > freq[i]){
                    check = 0;
                }
            }
            if(check != 0){
               ans += s.length();
            }
            map.clear();
        }

        return ans;
    }
}
