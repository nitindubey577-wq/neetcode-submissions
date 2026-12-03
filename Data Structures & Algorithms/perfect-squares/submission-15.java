class Solution {
     Integer[][] dp;
 int solve( int i ,  int amount){
      if( amount == 0) return 0;
             if (amount < 0) return 10000;
        if (i * i > amount) return 10000;
  
    if(dp[i][amount] != null) return dp[i][amount];
     
     int take =1+ solve( i,  amount-(i*i));
     int ntake= solve(i+1 , amount);
     return dp[i][amount] =Math.min(take , ntake);
 } 
         public int numSquares(int n) {
        dp = new Integer[n+1][n+1];
         int ans =solve(1 , n);
        
         return ans;
        
    }
}

 

  