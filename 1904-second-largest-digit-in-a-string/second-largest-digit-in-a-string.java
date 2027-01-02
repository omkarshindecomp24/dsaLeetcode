class Solution {
    public int secondHighest(String s) {
        int m=-1;
        int sm=-1;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if((ch-'a')<0  ||(ch-'a')>26 ){
                
                int a=ch-'0';
                if(a>m){
                  
                    sm=m;
                      m=a;
                }
                if( a<m && a>sm){
                    sm=a;
                }
            }
        }
        return sm;
    }
}