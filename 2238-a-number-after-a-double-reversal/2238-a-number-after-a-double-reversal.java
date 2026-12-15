class Solution {
    public boolean isSameAfterReversals(int num) {
        if(num==0){
            return true;
        }
        int c=num%10;
        if(c==0){
            return false;
        }
        return true;
    }
}