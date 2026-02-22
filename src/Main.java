import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Board board = new Board();

        System.out.println("Vil du spille som X eller O?");
        char human = scanner.next().toUpperCase().charAt(0);

        while (human != 'X' && human != 'O') {
            System.out.println("Ugyldigt valg. Vælg X eller O:");
            human = scanner.next().toUpperCase().charAt(0);
        }

        char aiChar = (human == 'X') ? 'O' : 'X';

        MinMaxAi ai = new MinMaxAi(aiChar, human);

        boolean humanTurn = (human == 'X');


        System.out.println("Hvilken depth vil du spille med? 1-9");
        int maxDepth = scanner.nextInt();

        while (maxDepth < 1 || maxDepth > 9){
            System.out.println("Ugyldig depth. Vælg tal mellem 1 og 9, kammerat! ");
            maxDepth = scanner.nextInt();
        }

        while (true) {
            board.printBoard();

            int result = checkWinner(board, aiChar, human);
            if (result != 2) {
                announceResult(result, aiChar, human);
                board.printBoard();
                break;
            }

            if (humanTurn) {
                int row, col;

                while (true) {
                    System.out.println("Indtast række (1-3): ");
                    row = scanner.nextInt() -1;
                    System.out.println("Indtast kolonne (1-3): ");
                    col = scanner.nextInt() -1;

                    if (row >= 0 && row < 3 && col >= 0 && col < 3 && board.board[row][col] == ' ') {
                        break;
                    } else {
                        System.out.println("Ugyldigt træk, prøv igen.");
                    }
                }

                board.board[row][col] = human;
                humanTurn = false;

            } else {
                System.out.println("AI tænker...");
                int[] move = ai.findBestMove(board, maxDepth);
                board.board[move[0]][move[1]] = aiChar;
                humanTurn = true;
            }
        }

        scanner.close();
    }

    // Returnerer:
    //  1 = AI vinder
    // -1 = Human vinder
    //  0 = Draw
    //  2 = Spillet fortsætter
    private static int checkWinner(Board board, char ai, char human) {

        // Rækker
        for (int i = 0; i < 3; i++) {
            if (board.board[i][0] == board.board[i][1] &&
                    board.board[i][1] == board.board[i][2] &&
                    board.board[i][0] != ' ') {

                return (board.board[i][0] == ai) ? 1 : -1;
            }
        }

        // Kolonner
        for (int i = 0; i < 3; i++) {
            if (board.board[0][i] == board.board[1][i] &&
                    board.board[1][i] == board.board[2][i] &&
                    board.board[0][i] != ' ') {

                return (board.board[0][i] == ai) ? 1 : -1;
            }
        }

        // Diagonaler
        if (board.board[0][0] == board.board[1][1] &&
                board.board[1][1] == board.board[2][2] &&
                board.board[0][0] != ' ') {

            return (board.board[0][0] == ai) ? 1 : -1;
        }

        if (board.board[0][2] == board.board[1][1] &&
                board.board[1][1] == board.board[2][0] &&
                board.board[0][2] != ' ') {

            return (board.board[0][2] == ai) ? 1 : -1;
        }

        if (!board.isMovesLeft()) {
            return 0;
        }

        return 2;
    }

    //denne sætning er ligegyldig

    private static void announceResult(int result, char ai, char human) {
        if (result == 1) {
            System.out.println("AI (" + ai + ") vinder!");
        } else if (result == -1) {
            System.out.println("Du (" + human + ") vinder!");
        } else {
            System.out.println("Uafgjort!");
        }
    }
}