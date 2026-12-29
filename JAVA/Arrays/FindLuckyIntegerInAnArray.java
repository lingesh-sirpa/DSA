class Solution {
    public int findLucky(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int freq = 1;
        int ans = -1;
        for(int i = 1; i < n; i++){
            if(arr[i] != arr[i - 1]){
                if(arr[i - 1] == freq){
                    ans = arr[i - 1];
                }
                freq = 1;
            }else{
                freq++;
            }
        }

        if(arr[n - 1] == freq){
            ans = arr[n - 1];
        }


        return ans;
    }
}
