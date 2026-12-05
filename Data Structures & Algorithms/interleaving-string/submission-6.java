
class Solution {
    Boolean[][] dp;
   boolean   help(  int c , int i   , int j , String s , String t , String ans){
        if(c == ans.length()) return true;
       // if ( i >= s.length() || j >= t.length()){   return false;        }
        if( dp[i][j] != null) return dp[i][j];
        boolean a= false;
        boolean b = false;
             if ( i < s.length() &&s.charAt(i) == ans.charAt((c)) ){
                b = help(c+1 ,i+1  , j , s , t , ans);
             }
          if ( j < t.length() && t.charAt(j) == ans.charAt((c)) ){
               a =  help(c+1 ,i  , j+1, s , t , ans);
             }
             return dp[i][j]= a || b; 
              
             }

    public boolean isInterleave(String s1, String s2, String s3) {if(s1.length() + s2.length() != s3.length()) return false;
        dp = new Boolean[s1.length()+1][s2.length()+1];
        return help( 0, 0 , 0 , s1, s2, s3);
    }
}
