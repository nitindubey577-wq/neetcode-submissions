class Solution {
    Integer[][] dp;
    int help( int i , int j , String s , String t){
        if( i >= s.length()) return t.length()-j;
         if( j >= t.length()) return s.length()-i;
         if( dp[i][j]  != null) return dp[i][j];
          if( s.charAt(i) == t.charAt(j)) {
            return help(i+1 , j+1  , s , t);
          }
 else      return dp[i][j]= 1 + Math.min(help(i + 1, j, s, t), Math.min(help(i + 1, j + 1, s, t), help(i, j + 1, s, t)));

    }
    public int minDistance(String word1, String word2) {
         dp = new Integer[word1.length()+1][word2.length()+1];
        return help( 0 , 0 , word1  , word2);
    }
}

