void main() {
    int[] dims = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();

    char[][] lair = readLairMatrix(dims);

    int[] playerPosition = new int[2];
    updatePlayerPosition(lair, playerPosition);

    char[] commands = IO.readln().toCharArray();

    boolean hasWon = false;

    for (char m : commands) {
        printLair(lair);
        hasWon = moveAndReturnIfPlayerHasWon(lair, playerPosition, m);

        lair = spreadBunnies(lair);
        if (hasWon || hasPlayerLost(lair, playerPosition)) break;
    }

    printLair(lair);
    IO.println("%s: %d %d".formatted(hasWon ? "won" : "dead", playerPosition[0], playerPosition[1]));
}

private boolean hasPlayerLost(char[][] lair, int[] playerPosition) {
    return lair[playerPosition[0]][playerPosition[1]] == 'B';
}

private void printLair(char[][] lair) {
    IO.println("------");
    for (char[] line : lair) IO.println(String.valueOf(line));
}

private char[][] spreadBunnies(char[][] lair) {
    char[][] updatedLair = new char[lair.length][lair[0].length];

    for (int r = 0; r < lair.length; r++) {
        for (int c = 0; c < lair[r].length; c++) {
//            if (lair[r][c] != 'B') {
//                if (updatedLair[r][c] != 'B') updatedLair[r][c] = lair[r][c];
//            } else markSpread(updatedLair, r, c);
            if (lair[r][c] == 'B') {
                markSpread(updatedLair, r, c);
            } else {
                if (updatedLair[r][c] != 'B') updatedLair[r][c] = lair[r][c];
            }
        }
    }

    return updatedLair;
}


private void markSpread(char[][] lair, int r, int c) {
    lair[r][c] = 'B';

    int up = r - 1;
    if (up >= 0 && lair[up][c] != 'B') lair[up][c] = 'B';

    int down = r + 1;
    if (down < lair.length && lair[down][c] != 'B') lair[down][c] = 'B';

    int left = c - 1;
    if (left >= 0 && lair[r][left] != 'B') lair[r][left] = 'B';

    int right = c + 1;
    if (right < lair[r].length && lair[r][right] != 'B') lair[r][right] = 'B';
}

private boolean moveAndReturnIfPlayerHasWon(char[][] lair, int[] playerPosition, char direction) {
    int playerRow, nextRow, playerCol, nextCol;
    boolean hasWon = false;

    playerRow = nextRow = playerPosition[0];
    playerCol = nextCol = playerPosition[1];

    switch (direction) {
        case 'L':
            nextCol = playerCol - 1;
            if (nextCol < 0) hasWon = true;;
            break;

        case 'R':
            nextCol = playerCol + 1;
            if (nextCol >= lair[0].length) hasWon = true;;
            break;

        case 'U':
            nextRow = playerRow - 1;
            if (nextRow < 0) hasWon = true;;
            break;

        case 'D':
            nextRow = playerRow + 1;
            if (nextRow >= lair.length) hasWon = true;;
            break;
    }

    if (!hasWon) {
        playerPosition[0] = nextRow;
        playerPosition[1] = nextCol;

        if (lair[nextRow][nextCol] != 'B') lair[nextRow][nextCol] = 'P';
    }

    lair[playerRow][playerCol] = '.';

    return hasWon;
}

private void updatePlayerPosition(char[][] lair, int[] playerPosition) {
    for (int r = 0; r < lair.length; r++) {
        for (int c = 0; c < lair[r].length; c++) {
            if (lair[r][c] == 'P') {
                playerPosition[0] = r;
                playerPosition[1] = c;
            }
        }
    }
}

private char[][] readLairMatrix(int[] dims) {
    int rows = dims[0];
    int cols = dims[1];
    char[][] matrix = new char[rows][cols];

    for (int r = 0; r < rows; r++) matrix[r] = IO.readln().toCharArray();

    return matrix;
}