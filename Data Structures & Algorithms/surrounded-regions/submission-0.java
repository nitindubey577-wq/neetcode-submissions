class Solution {
    void dfs( int i , int j , char[][] board){
        if( i >= board.length || j >= board[0].length || i <0 || j <0|| board[i][j] != 'O' ){
            return;
        }
        board[i][j] = '5';
        dfs( i+1 , j  , board);
         dfs( i , j+1  , board);
        dfs( i-1 , j  , board);
         dfs( i , j-1  , board);
    
    }
    public void solve(char[][] board) {
        for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board[0].length; j++) {
        if (i == 0 || j == 0 || i == board.length - 1 || j == board[0].length - 1) {
        if (board[i][j] == 'O') {
        dfs(i, j, board);
                    }
                }
            }
        }
        for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board[0].length; j++) {
            if( board[i][j] == 'O') board[i][j] = 'X';
            if( board[i][j] == '5') board[i][j] = 'O';

    }
        }
    }
}
