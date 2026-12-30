class Solution {
    int max;
    int l = -1;
    int h = -1;

    public String longestPalindrome(String s) {
        l = -1;
        h = -1;
        max = -1;
        boolean[] bl = new boolean[s.length()];
        recurse(0, 0, s, bl);
        everecurse(0, 1, s, new boolean[s.length()]);
        StringBuilder k = new StringBuilder();
        for (int p = l; p <= h; p++) {
            k.append(s.charAt(p));
        }
        //  l=0;
        //  h=0;
        return k.toString();
    }

    void recurse(int i, int j, String s, boolean[] bl) {
        if (i - j <= -1 || i + j >= s.length())
            return;
        if (!bl[i]) {
        
            bl[i] = true;
                recurse(i + 1, 0, s, bl);
        }
        if (s.charAt(i - j) == s.charAt(i + j)) {
            max = Math.max(max, 2*j + 1);
            if (max == 2 * j + 1) {
                l = i - j;
                h = i + j;
            }
            recurse(i, j + 1, s, bl);
        } else
            return;

    }

    void everecurse(int i, int j, String s, boolean[] bl) {
        if (i <= -1 || j >= s.length())
            return;
        if (!bl[i]) {
           
            bl[i] = true;
             everecurse(i + 1, j + 1, s, bl);
        }
        if (s.charAt(i) == s.charAt(j)) {
            max = Math.max(max, j - i + 1);
            if (max == j - i + 1) {
                l = i;
                h = j;
            }
            everecurse(i - 1, j + 1, s, bl);
        } else
            return;

    }
}