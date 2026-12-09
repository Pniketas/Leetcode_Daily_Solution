class Solution {
    public String simplifyPath(String path) {
        Deque<String>st= new ArrayDeque<>();
        String[] paths=path.split("/");
        for(String sb:paths){
            if( sb.isEmpty() ||sb.equals(".")) continue;
            else if(sb.equals("..")){
                if(!st.isEmpty()) st.pop();
            }else{
                st.push(sb);
            }
        }
        StringBuilder stb=new StringBuilder();
        while(!st.isEmpty()){
            stb.append("/");
            stb.append(st.removeLast());
        }
        return stb.length()==0?"/": new String(stb);
    }
}