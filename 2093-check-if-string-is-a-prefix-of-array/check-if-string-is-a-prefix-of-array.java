class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;

        for (String x : words) {
          
            for (int j = 0; j < x.length(); j++) {
                  if(i==s.length() && j<x.length())return false;

                if (i < s.length() && x.charAt(j) != s.charAt(i)) {
                    return false;

                }

                i++;
                 

            }
            if(i==s.length())return true;
        }
        if (i < s.length())
            return false;

        return true;
    }
}