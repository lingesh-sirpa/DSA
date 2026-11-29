class Solution {
    public boolean check(String s, int i, int j){
        while(i < j){
          if(s.charAt(i) != s.charAt(j)){
             return false;
          }
          i++; j--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int i = 0; int j = s.length() - 1;
        while(i < j){
            char chi = s.charAt(i);
            char chj = s.charAt(j);
            if(chi != chj){
                return (check(s, i + 1, j) || check(s, i, j - 1));
            }
            i++; j--;
        }

        return true;
    }
}
