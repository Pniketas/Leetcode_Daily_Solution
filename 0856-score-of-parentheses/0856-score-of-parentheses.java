class Solution {
    public int scoreOfParentheses(String s) {
        Deque<Integer> st=new ArrayDeque<>();
        st.push(0);
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(0);
            }else{
                int inner=st.pop();
                int max=Math.max(2*inner,1);
                st.push(st.pop()+max);
            }
        }
        return st.peek();
    }
}