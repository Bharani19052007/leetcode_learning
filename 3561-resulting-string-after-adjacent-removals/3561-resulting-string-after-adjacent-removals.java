class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.isEmpty()){
                char top=stack.peek();
                int dif=Math.abs(top-ch);
                if(dif==1||dif==25){
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        StringBuilder sb=new StringBuilder(); 
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}