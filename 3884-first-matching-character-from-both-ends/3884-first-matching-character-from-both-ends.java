class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();

        char ch [] =s.toCharArray();

        int i =0;
        while(i<n){
            if(ch[i] == ch[n-i-1]){
                return i;
            }
            i++;
        
        }
        return -1;
        
    }
}