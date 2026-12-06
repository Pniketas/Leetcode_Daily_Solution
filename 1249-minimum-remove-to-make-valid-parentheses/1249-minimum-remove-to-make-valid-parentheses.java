class Solution {
    public String minRemoveToMakeValid(String s) {
        Deque<Integer> int_st=new ArrayDeque<>();
        Deque<Character> ch_st= new ArrayDeque<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                continue;
            }else{
                if(ch=='('){
                    ch_st.push(ch);
                    int_st.push(i);
                }else if(!ch_st.isEmpty() && (ch_st.peek()=='(' && ch==')')){
                    ch_st.pop();
                    int_st.pop();
                }else{
                    int_st.push(i);
                }
            }
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(!int_st.isEmpty() && i==int_st.peekLast()){
                int_st.removeLast();
            }else{
                ans.append(s.charAt(i));
            }
        }
        return new String(ans);
    }
}