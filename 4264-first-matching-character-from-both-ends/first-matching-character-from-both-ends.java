class Solution {
    public int firstMatchingIndex(String s) {
        int i=0,j=s.length()-1;
        while(i<=j && s.charAt(i)!=s.charAt(j)){
            i++;
            j--;
        }
        if(i>j)return -1;
        return i;
    }
}