class Solution {
    public int maximizeExpressionOfThree(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max1=Integer.MIN_VALUE,max2=Integer.MIN_VALUE;
        for(int i:nums){
            if(i<min){
                min=i;
            }
            if(i>max1){
                max2=max1;
                max1=i;
            }
            else if(i>max2){
                max2=i;
            }
        }
        return max1+max2-min;
    }
}