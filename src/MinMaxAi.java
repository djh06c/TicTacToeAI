public class MinMaxAi {

    private final char ai;
    private final char human;

    private static final int[][] VALUES = {
            {3, 2, 3},
            {2, 4, 2},
            {3, 2, 3}
    };

    public MinMaxAi(char ai, char human) {
        this.ai = ai;
        this.human = human;
    }

    public int[] findBestMove(Board board, int maxDepth) {
        int bestVal = Integer.MIN_VALUE;
        int[] bestMove = {-1, -1};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board.board[i][j] == ' ') {
                    board.board[i][j] = ai;

                    int moveVal = minimax(board, 0, maxDepth, false, Integer.MIN_VALUE, Integer.MAX_VALUE);

                    board.board[i][j] = ' ';

                    if (moveVal > bestVal) {
                        bestMove[0] = i;
                        bestMove[1] = j;
                        bestVal = moveVal;
                    }
                }
            }
        }

        return bestMove;
    }

    private int minimax(Board board, int depth, int maxDepth, boolean isMax, int alpha, int beta) {

        int terminalScore = evaluateWinLoss(board);
        if (terminalScore != 0) {
            return terminalScore > 0 ? terminalScore - depth : terminalScore + depth;
        }

        if (!board.isMovesLeft()) {
            return 0; // draw
        }

        if (depth >= maxDepth) {
            return heuristic(board);
        }

        if (isMax) {
            int best = Integer.MIN_VALUE;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (board.board[i][j] == ' ') {
                        board.board[i][j] = ai;

                        best = Math.max(best, minimax(board, depth + 1, maxDepth, false, alpha, beta));

                        board.board[i][j] = ' ';

                        alpha = Math.max(alpha, best);
                        if (beta <= alpha) {
                            return best;
                        }
                    }
                }
            }
            return best;

        } else {
            int best = Integer.MAX_VALUE;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (board.board[i][j] == ' ') {
                        board.board[i][j] = human;

                        best = Math.min(best, minimax(board, depth + 1, maxDepth, true, alpha, beta));

                        board.board[i][j] = ' ';

                        beta = Math.min(beta, best);
                        if (beta <= alpha) {
                            return best; // prune
                        }
                    }
                }
            }
            return best;
        }
    }

    private int evaluateWinLoss(Board board) {

        // Rækker
        for (int row = 0; row < 3; row++) {
            if (board.board[row][0] == board.board[row][1] &&
                    board.board[row][1] == board.board[row][2] &&
                    board.board[row][0] != ' ') {

                if (board.board[row][0] == ai) return +10;
                if (board.board[row][0] == human) return -10;
            }
        }

        for (int col = 0; col < 3; col++) {
            if (board.board[0][col] == board.board[1][col] &&
                    board.board[1][col] == board.board[2][col] &&
                    board.board[0][col] != ' ') {

                if (board.board[0][col] == ai) return +10;
                if (board.board[0][col] == human) return -10;
            }
        }

        if (board.board[0][0] == board.board[1][1] &&
                board.board[1][1] == board.board[2][2] &&
                board.board[0][0] != ' ') {

            if (board.board[0][0] == ai) return +10;
            if (board.board[0][0] == human) return -10;
        }

        if (board.board[0][2] == board.board[1][1] &&
                board.board[1][1] == board.board[2][0] &&
                board.board[0][2] != ' ') {

            if (board.board[0][2] == ai) return +10;
            if (board.board[0][2] == human) return -10;
        }

        return 0;
    }

    private int heuristic(Board board) {
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board.board[i][j] == ai) sum += VALUES[i][j];
                else if (board.board[i][j] == human) sum -= VALUES[i][j];
            }
        }
        return sum;
    }
}