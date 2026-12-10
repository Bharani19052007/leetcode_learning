class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] op:operations){
            int oldval=op[0];
            int newval=op[1];
            int idx=map.get(oldval);
            nums[idx]=newval;
            map.put(newval,idx);
            map.remove(oldval);
        }
        return nums;
    }
}