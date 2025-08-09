package backtracking;

public class NQueen {
    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];
        System.out.println(queen(board,0));
    }

    public static int queen(boolean[][] board,int row){
        //if all queens are placed return
        if(board.length==row){
            display(board);
            System.out.println();
            return 1;
        }

        //for how many solution
        int count = 0;

        //placing queen and checking for every row and col
        for(int col=0;col<board.length;col++){
            //placing the if it is safe
            if(isSafe(board,row,col)){
                board[row][col] = true;
                count += queen(board,row+1);
                board[row][col] = false;
            }
        }
        return count;
    }

    private static boolean isSafe(boolean[][] board, int row, int col) {
        //checking for vertical
        for(int i=0;i<row;i++){
            if(board[i][col]){
                return false;
            }
        }

        //diagonal left
        int minLeft = Math.min(row,col);
        for(int i=1;i<=minLeft;i++){
            if(board[row-i][col-i]){
                return false;
            }
        }

        //diagonal Right
        int minRight = Math.min(row,board.length-1-col);
        for(int i=1;i<=minRight;i++){
            if(board[row-i][col+i]){
                return false;
            }
        }
        return true;
    }

    private static void display(boolean[][] board) {
        for(boolean[] arr : board){
            for(boolean c:arr){
                if(c){
                    System.out.print("Q");
                }else{
                    System.out.print(("X"));
                }
            }
            System.out.println();
        }
    }


}
