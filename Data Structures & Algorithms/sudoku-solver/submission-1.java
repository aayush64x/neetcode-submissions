class Solution {
    public void solveSudoku(char[][] board) {
        //choices 
        // I have number 1-9 to choose for empty spaces
        //constraints  
        // when I fill the number it should satisfy the row column and subgrid
        // goals
        // fill the empty spaces with valid number

        solve(board, 0, 0);
    }
    public boolean solve(char[][] board, int row, int column){
        // this method should place number in the specific row and column and validate if this is a valid number for row column and subgrid

        if(row == 9){
            return true; 
        }
        if(column == 9){
            return solve(board, row + 1, 0);
        }
        if(board[row][column] != '.'){
            return solve(board, row, column + 1); 
        }
        for(char i = '1'; i<= '9'; i++){
            board[row][column] = i; 
            if(valid(board, row, column)){
                if(solve(board, row, column+1)){
                    return true; 
                }
            }
            board[row][column] = '.';
            
        }
        return false; 

        
    }
    public boolean valid(char[][] board, int row, int col) {
        char num = board[row][col];

        // Check row
        for (int j = 0; j < 9; j++) {
            if (j != col && board[row][j] == num) {
                return false;
            }
        }

        // Check column
        for (int i = 0; i < 9; i++) {
            if (i != row && board[i][col] == num) {
                return false;
            }
        }

        // Find the top-left corner of the 3x3 box
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;

        // Check 3x3 subgrid
        for (int i = boxRow; i < boxRow + 3; i++) {
            for (int j = boxCol; j < boxCol + 3; j++) {

                if ((i != row || j != col) && board[i][j] == num) {
                    return false;
                }
            }
        }

        return true;
    }
}