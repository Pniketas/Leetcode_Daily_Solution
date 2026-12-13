class Solution {
    public String replaceDigits(String s) {
       StringBuilder sb=new StringBuilder();
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(!(ch>='0' && ch<='9')){
            sb.append(ch);
        }else{
            char prev=s.charAt(i-1);
            sb.append((char) (prev + ch-'0'));
        }
       } 
       return new String(sb);
    }
}