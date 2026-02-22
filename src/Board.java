public class Board {
    char[][] board = new char[3][3];

    public Board(){
        for (int i = 0; i < 3; i++){
            for (int j = 0; j <3; j++){
                board[i][j] = ' ';
            }
        }
    }

    public void printBoard(){
        for (int i = 0; i < 3; i++){
            System.out.println(board[i][0] + "|" + board[i][1] + "|" + board[i][2]);
        }
        System.out.println("-----");
    }

    public boolean isMovesLeft() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return true;
                }
            }
        }
        return false;
    }
}
