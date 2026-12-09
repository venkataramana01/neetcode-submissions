class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        char[] ch=s.toCharArray();
        for(int i=0;i<s.length();i++){
            if(stack.isEmpty()){
                stack.push(ch[i]);
                continue;
            }
            if((ch[i]==')' && stack.peek()=='(') || (ch[i]=='}' && stack.peek()=='{') || (ch[i]==']' && stack.peek()=='[')){
                stack.pop();
            }else if(ch[i]==')' || ch[i]=='}' || ch[i]==']'){
                return false;
            }else{
                stack.push(ch[i]);
            }
        }
        return stack.isEmpty();
    }
}
