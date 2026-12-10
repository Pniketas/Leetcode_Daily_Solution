class Solution {
    public String decodeString(String s) {
        Stack<Integer> numSt=new Stack<>();
        Stack<String> strSt=new Stack<>();
        int num=0;
        String current="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                num=num*10 + (ch-'0');
            }else if(ch=='['){
                numSt.push(num);
                strSt.push(current);
                num=0;
                current="";
            }else if(ch==']'){
                String prev=strSt.pop();
                int rep=numSt.pop();
                prev=prev+ current.repeat(rep);
                current=prev;
            }else{
                current=current+ch;
            }
        }
        return current;
    }
}