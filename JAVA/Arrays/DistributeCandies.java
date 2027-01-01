class Solution {
    public int distributeCandies(int[] candyType) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : candyType){
            set.add(i);
        }
        int eat = candyType.length / 2;
        if(set.size() <= eat){
            return set.size();
        }
        return eat;
    }
}
