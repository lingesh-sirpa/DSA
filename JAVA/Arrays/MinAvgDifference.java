class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sufSum = 0; long prefSum = 0;
        for(int i : nums){
            sufSum += i;
        }

        long min = Long.MAX_VALUE;
        int ans = 0; int n = nums.length;
        for(int i = 0; i < n; i++){
            prefSum += nums[i];
            sufSum -= nums[i];
            long left = (prefSum)/(i + 1);
            long right = (i == n - 1) ? 0 : (sufSum)/(n - i - 1);
            if(Math.abs(left - right) < min){
                min = Math.abs(left - right);
                ans = i;
            }
        }

        return ans;
    }
}
