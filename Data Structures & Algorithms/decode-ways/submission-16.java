class Solution {
    Integer[] dp;
    int  help( int i , String s)
    {
          if( i >= s.length()) return 1;
        if( s.charAt(i) == '0') return 0;
    
        int take =  help( i+1  , s);
        int ntake = 0;
        if( dp[i] !=  null) return dp[i];

        if (i + 1 < s.length() && s.charAt(i) < '3' &&
            (s.charAt(i) == '1' || s.charAt(i + 1) <= '6')) {
            ntake = help(i + 2, s);
        }
              
  return   dp[i] = take + ntake;
    }
    public int numDecodings(String s) {
        dp = new Integer[s.length()+1];
        return help( 0 , s);
    }
}
