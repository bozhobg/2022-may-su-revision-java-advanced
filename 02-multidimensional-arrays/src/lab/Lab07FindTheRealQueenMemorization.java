void main() {
    char[][] board = read8x8Board();
    boolean[][] queens = new boolean[8][8];
    boolean[][] attacked = new boolean[8][8];

    markPositions(board, queens, attacked);
    printRealQueen(queens, attacked);
}

private void printRealQueen(boolean[][] queens, boolean[][] attacked) {
    for (int r = 0; r < 8; r++) {
        for (int c = 0; c < 8; c++) {
            if (queens[r][c] && !attacked[r][c]) {
                IO.println(r + " " + c);
//    only one real queen
                return;
            }
        }
    }
}

private void markPositions(char[][] board, boolean[][] queens, boolean[][] attacked) {
    for (int r = 0; r < 8; r++) {
        for (int c = 0; c < 8; c++) {
            if (board[r][c] == 'q') {
                queens[r][c] = true;
                markAttacked(r, c, attacked);
            }
        }
    }
}

private void markAttacked(int row, int col, boolean[][] attacked) {
//    left: row, col - 1, c--
    for (int c = col - 1; c >= 0; c--) attacked[row][c] = true;
//    right: row, col + 1, c++
    for (int c = col + 1; c < 8; c++) attacked[row][c] = true;
//    up: col, row - 1, r--
    for (int r = row - 1; r >= 0; r--) attacked[r][col] = true;
//    down: col, row + 1, r++
    for (int r = row + 1; r < 8; r++) attacked[r][col] = true;
//    up-left: r--, c--
    for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) attacked[r][c] = true;
//    up-right: r--, c++
    for (int r = row - 1, c = col + 1; r >= 0 && c < 8; r--, c++) attacked[r][c] = true;
//    down-left: r++, c--
    for (int r = row + 1, c = col - 1; r < 8 && c >= 0; r++, c--) attacked[r][c] = true;
//    down-right: r++, c++
    for (int r = row + 1, c = col + 1; r < 8 && c < 8; r++, c++) attacked[r][c] = true;
}

private char[][] read8x8Board() {
    char[][] board = new char[8][8];

    for (int r = 0; r < board.length; r++) {
        board[r] = IO.readln().replaceAll("\\s+", "").toCharArray();
    }

    return board;
}
