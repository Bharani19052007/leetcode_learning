class Solution {
    public long maxProduct(int[] nums) {
        long firstMax=0,secondMax=0;
        for(int num:nums){
            long i=Math.abs((long)num);
            if(i>firstMax){
                secondMax=firstMax;
                firstMax=i;
            }
            else if(i>secondMax){
                secondMax=i;
            }
        }
        return firstMax*secondMax*100000L;
    }
}