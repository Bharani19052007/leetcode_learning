class Solution {
    public int[] sortByReflection(int[] nums) {
        int n=nums.length;
        int[][] pair=new int[n][2];
        int[] ans=new int[n];
        int j=0;
        for(int i=0;i<nums.length;i++){
            String s=Integer.toBinaryString(nums[i]);
            String rev=new StringBuilder(s).reverse().toString();
            int num=Integer.parseInt(rev,2);
            pair[i][0]=nums[i];
            pair[i][1]=num;
        }
        Arrays.sort(pair,(a,b)->{
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);
        });
        for(int i=0;i<n;i++){
            ans[i]=pair[i][0];
        }
        return ans;
    }
}