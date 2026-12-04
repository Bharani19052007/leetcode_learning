class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(sb.length()>0){
                char top=sb.charAt(sb.length()-1);
                int dif=Math.abs(ch-top);
                if(dif==1||dif==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}