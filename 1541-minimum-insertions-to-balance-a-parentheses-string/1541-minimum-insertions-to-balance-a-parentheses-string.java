class Solution {
    public int minInsertions(String s) {
        Stack<Character> st=new Stack<>();
        int insert=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(ch);
            }else if(!st.empty() && st.peek()=='(' && ch==')'){
                if(i+1!=s.length() && s.charAt(i+1)==')'){
                    st.pop();
                    i=i+1;
                }else{
                    st.pop();
                    insert++;
                }
            }else{
                if(i+1!=s.length() &&  s.charAt(i+1)==')'){
                    insert++;
                    i=i+1;
                }else{
                    insert=insert+2;
                }
            }
        }
        return st.size()*2 + insert;
    }
}