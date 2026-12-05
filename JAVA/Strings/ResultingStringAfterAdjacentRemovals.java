class Solution {
    public String resultingString(String s) {

        Stack<Character> st = new Stack<>();
        int i = 0;
        while(i < s.length()){
            int check = -1;
            if(st.size() > 0){
                char ch = st.peek();
                if(Math.abs(ch - s.charAt(i)) == 1 || Math.abs(ch - s.charAt(i)) == 25){
                    check = 0;
                    st.pop();
                }
            }

            if(check != 0){
              st.push(s.charAt(i));
            }
            i++;
        }

       StringBuilder ans = new StringBuilder();
       while(st.size() > 0){
          ans.append(st.pop());
       }

       ans.reverse();
       return ans.toString();
    }
}
