class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for(int[] i : operations){
            int oldVal = i[0];
            int newVal = i[1];
            int idx = map.get(oldVal);
            nums[idx] = newVal;
            map.remove(oldVal);
            map.put(newVal, idx);
        }

        return nums;
    }
}
