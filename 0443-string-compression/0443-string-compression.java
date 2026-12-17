class Solution {
    public int compress(char[] chars) {
        String res="";
        int count=1;
        for(int i=1;i<chars.length;i++){
            if(chars[i]==chars[i-1]){
                count++;
            }
            else{
                res+=chars[i-1];
                if(count>1){
                    res+=count;
                }
                count=1;
            }
        }
        res+=chars[chars.length-1];
        if(count>1){
            res+=count;
        }
        for(int i=0;i<res.length();i++){
            chars[i]=res.charAt(i);
        }
        return res.length();
    }
}