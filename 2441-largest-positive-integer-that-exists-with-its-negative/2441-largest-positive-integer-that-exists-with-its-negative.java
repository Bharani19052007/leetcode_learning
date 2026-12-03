class Solution {
    public int findMaxK(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int max=-1;
        for(int i:nums){
            if(set.contains(-i)){
                max=Math.max(i,max);
            }
        }
        return max;
    }
}