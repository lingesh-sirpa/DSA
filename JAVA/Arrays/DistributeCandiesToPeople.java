class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int[] ans = new int[num_people];
        int i = 0;
        int candiesDist = 1;
        while(candies > 0){
           ans[i] += candiesDist;
           candies -= candiesDist;
           candiesDist++;
           if(candies <= candiesDist){
             candiesDist = candies;
           }
           if(i == ans.length - 1){
             i = 0;
           }else{
             i++;
           }
        }

        return ans;
    }
}
