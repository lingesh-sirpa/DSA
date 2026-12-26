class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        List<Integer> ans = new ArrayList<>();
        for(int i : bulbs){
            if(arr[i] == 0){
                arr[i] = 1;
            }else{
                arr[i] = 0;
            }
        }
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 1){
                ans.add(i);
            }
        }
        return ans;
    }
}
