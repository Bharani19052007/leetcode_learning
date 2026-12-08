class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefix=new long[nums.length];
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        int n=nums.length;
        long total=prefix[n-1];
        long ans=Long.MAX_VALUE;
        int min=0;
        for(int i=0;i<nums.length;i++){
            long left=(prefix[i]/(i+1));
            long right=0;
            if(i!=n-1){
                right=(total-prefix[i])/(n-i-1);
            }
            long diff=Math.abs(left-right);
            if(diff<ans){
                ans=diff;
                min=i;
            }
        }
        return min;
    }
}