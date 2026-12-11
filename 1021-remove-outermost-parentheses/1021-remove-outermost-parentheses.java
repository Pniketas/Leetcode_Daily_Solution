class Solution {
    public String removeOuterParentheses(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(st.empty()){
                st.push(ch);
            }else if(!st.empty() && ch=='('){
                st.push(ch);
                sb.append(ch);
            }else if(!st.empty() && st.size()>1 && ch==')'){
                sb.append(ch);
                st.pop();
            }else{
                st.pop();
            }
        }
        return new String(sb);
    }
}