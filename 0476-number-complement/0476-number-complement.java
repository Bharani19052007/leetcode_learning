class Solution {
    public int findComplement(int num) {
        char[] binary=Integer.toBinaryString(num).toCharArray();
        for(int i=0;i<binary.length;i++){
            if(binary[i]=='0'){
                binary[i]='1';
            }
            else{
                binary[i]='0';
            }
        }
        String s=new String(binary);
        return Integer.parseInt(s,2);
    }
}