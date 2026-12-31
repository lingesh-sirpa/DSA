class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 2;
        int[] arr = new int[n];
        for(int[] i : edges){
            arr[i[0]]++;
            arr[i[1]]++;
        }

        int max = Integer.MIN_VALUE;
        int ans = -1;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
                ans = i;
            }
        }

        return ans;
    }
}
