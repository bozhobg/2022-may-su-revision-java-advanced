void main() {
    char[][] board = read8x8Board();

    printRealQueen(board);
}

private void printRealQueen(char[][] board) {
//    TODO: with memorization
//    TODO: with recursion attacked => do next found queen
//    boolean[][] isAttacked = new boolean[8][8];
//    boolean[][] isChecked = new boolean[8][8];

    for (int r = 0; r < 8; r++) {
        for (int c = 0; c < 8; c++) {
            if (board[r][c] == 'q' && isPositionNotAttacked(board, r, c)) {
                IO.println(r + " " + c);
                return;
            }
        }
    }
}

private boolean isPositionNotAttacked(char[][] board, int row, int col) {
//    left
    for (int c = col - 1; c >= 0; c--) if (board[row][c] == 'q') return false;
//    right
    for (int c = col + 1; c < 8; c++) if (board[row][c] == 'q') return false;
//    up
    for (int r = row - 1; r >= 0; r--) if (board[r][col] == 'q') return false;
//    down
    for (int r = row + 1; r < 8; r++) if (board[r][col] == 'q') return false;

//    up-left
    for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) if (board[r][c] == 'q') return false;
//    up-right
    for (int r = row - 1, c = col + 1; r >= 0 && c < 8; r--, c++) if (board[r][c] == 'q') return false;
//    down-left
    for (int r = row + 1, c = col - 1; r < 8 && c >= 0; r++, c--) if (board[r][c] == 'q') return false;
//    down-right
    for (int r = row + 1, c = col + 1; r < 8 && c < 8; r++, c++) if (board[r][c] == 'q') return false;

    return true;
}

private char[][] read8x8Board() {
    char[][] board = new char[8][8];

    for (int r = 0; r < board.length; r++) {
        board[r] = IO.readln().replaceAll("\\s+", "").toCharArray();
    }

    return board;
}