class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<s.length()) return "";
        int freq[]=new int[256];
        int uniqueCount=0;
        for(char ch:t.toCharArray()){
            if(freq[ch]==0) uniqueCount++;
            freq[ch]++;
        }
        int left=0;
        int s_fre[]=new int[256];
        int formed=0;
        int curr_window=0;
        int min_window=Integer.MAX_VALUE;
        int start=0;
        int ending=s.length()-1;
        for(int right=0;right<s.length();right++){
            char r_ch=s.charAt(right);
            s_fre[r_ch]++;
            if(s_fre[r_ch]>0 && s_fre[r_ch]==freq[r_ch]){
                formed++;
            }
            while(uniqueCount==formed){
                curr_window=right-left+1;
                if(min_window>curr_window){
                    start=left;
                    ending=right+1;
                    min_window=curr_window;
                }
                char l_ch=s.charAt(left);
                s_fre[l_ch]--;
                if(s_fre[l_ch]>=0 && s_fre[l_ch]<freq[l_ch]){
                    formed--;
                }
                left++;
            }
        }
        return min_window==Integer.MAX_VALUE?"": s.substring(start,ending);
    }
}