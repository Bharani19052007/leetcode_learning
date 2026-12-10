class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        Set<Integer> set=new HashSet<>();
        for(int i:banned){
            set.add(i);
        }
        long sum=0,count=0;
        for(int i=1;i<=n;i++){
            if(!set.contains(i)){
                sum+=i;
                if(sum<=maxSum){
                    count++;
                }
            }
        }
        return (int)count;
    }
}