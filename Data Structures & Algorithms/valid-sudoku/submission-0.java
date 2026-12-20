class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
                if(check(board,i,j,board[i][j])) {return false;}
    
            }
    
        
    }
    return true;
    }
    public boolean check(char[][] board,int k,int l,char ch){
        for(int m=0;m<9;m++ ){
            if(m==k) continue;
            if(board[m][l]==ch) return true;
        }
         for(int m=0;m<9;m++ ){
            if(m==l) continue;
            if(board[k][m]==ch) return true;
        }
        int st=(k/3)*3;
        int t=(l/3)*3;
        for(int i=st;i<st+3;i++){
            for(int j=t;j<t+3;j++){
                if(i==k&&j==l) continue;
                if(board[i][j]==ch) return true;
            }
        }
        return false;
    }
}
