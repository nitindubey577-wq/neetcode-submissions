class Solution {
    Integer[][] dp;
    int help( int i   , int j , String s , String t){
        if ( i >= s.length() || j >= t.length()){
            return 0;        }
            if( dp[i][j] != null) return dp[i][j];
             if ( s.charAt(i) == t.charAt((j)) ){
                return dp[i][j] =  1+ help(i+1  , j+1 , s , t);
             }
                return dp[i][j]= Math.max(  help(i  , j+1 , s , t) ,  help(i+1  , j, s , t));
             }
    
    public int longestCommonSubsequence(String text1, String text2) {
        dp = new Integer[text1.length()+1][text2.length()+1];
        return help(  0 , 0 , text1, text2);
    }
}
