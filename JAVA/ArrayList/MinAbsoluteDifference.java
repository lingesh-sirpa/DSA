class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] nums) {
        Arrays.sort(nums);
        int mindiff = Integer.MAX_VALUE;
        for(int i = 1; i < nums.length; i++){
           if(Math.abs(nums[i] - nums[i - 1]) < mindiff){
             mindiff = Math.abs(nums[i] - nums[i - 1]);
           }
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 1; i < nums.length; i++){
            if(Math.abs(nums[i] - nums[i - 1]) == mindiff){
                List<Integer> li = new ArrayList<>();
                li.add(nums[i - 1]);
                li.add(nums[i]);
                ans.add(li); 
            }
        }

        return ans;
    }
}
