class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String ch=tokens[i];
            if(ch.equals("+")){
                int a1=st.pop();
                int a2=st.pop();
                st.push(a1+a2);
            }else if(ch.equals("-")){
                int s1=st.pop();
                int s2=st.pop();
                st.push(s2-s1);
            }else if(ch.equals("*")){
                int m1=st.pop();
                int m2=st.pop();
                st.push(m1*m2);
            }else if( ch.equals("/")){
                int d1=st.pop();
                int d2=st.pop();
                st.push(d2/d1);
            }else{
                int n=Integer.parseInt(ch);
                st.push(n);
            }
        }
        return st.pop();
    }
}