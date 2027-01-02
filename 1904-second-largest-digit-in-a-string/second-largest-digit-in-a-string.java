class Solution {
    public int secondHighest(String s) {
        int m=-1;
        int sm=-1;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if((s.charAt(i)-'a')<0  ||(s.charAt(i)-'a')>26 ){
                
                int a=Integer.parseInt(""+ch);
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