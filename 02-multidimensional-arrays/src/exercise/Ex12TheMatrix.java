void main() {
    int[] dims = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    final int ROWS = dims[0];
    final int COLS = dims[1];

    char[][] matrix = readMatrix(ROWS, COLS);

    final char FILL_CHAR = IO.readln().charAt(0);
    int[] startPosition = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    final char START_CHAR = matrix[startPosition[0]][startPosition[1]];

//    dfsFill(matrix, START_CHAR, FILL_CHAR, startPosition[0], startPosition[1]);
//    bfsFillQueue(matrix, START_CHAR, FILL_CHAR, startPosition);
    dfsFillStack(matrix, START_CHAR, FILL_CHAR, startPosition);

    printMatrix(matrix);
}

private void dfsFillStack(char[][] matrix, char startChar, char fillChar, int[] initialPosition) {
    Deque<int[]> stack = new ArrayDeque<>();
    stack.push(initialPosition);

    while (!stack.isEmpty()) {
        int[] position = stack.pop();
        int row = position[0];
        int col = position[1];

        if (row < 0 || row >= matrix.length) continue;
        if (col < 0 || col >= matrix[row].length) continue;

        if (matrix[row][col] == startChar) {
            matrix[row][col] = fillChar;

//            order matters for where dfs goes deep first (order should be as recursion)
            stack.push(new int[]{row, col + 1});
            stack.push(new int[]{row, col - 1});
            stack.push(new int[]{row + 1, col});
            stack.push(new int[]{row - 1, col});
        }
    }
}

private void bfsFillQueue(char[][] matrix, char startChar, char fillChar, int[] initialPosition) {
    Deque<int[]> queue = new ArrayDeque<>();
    queue.offer(initialPosition);

    while (!queue.isEmpty()) {
        int[] position = queue.pop();
        int row = position[0];
        int col = position[1];

        if (row < 0 || row >= matrix.length) continue;
        if (col < 0 || col >= matrix[row].length) continue;

        if (matrix[row][col] == startChar) {
            matrix[row][col] = fillChar;
            queue.offer(new int[]{row - 1, col});
            queue.offer(new int[]{row + 1, col});
            queue.offer(new int[]{row, col - 1});
            queue.offer(new int[]{row, col + 1});
        }
    }
}

private void dfsFill(char[][] matrix, char startChar, char fillChar, int row, int col) {
    if (matrix[row][col] != startChar) {
        return;
    } else {
        matrix[row][col] = fillChar;
    }

    int up = row - 1;
    if (up >= 0) dfsFill(matrix, startChar, fillChar, up, col);

    int down = row + 1;
    if (down < matrix.length) dfsFill(matrix, startChar, fillChar, down, col);

    int left = col - 1;
    if (left >= 0) dfsFill(matrix, startChar, fillChar, row, left);

    int right = col + 1;
    if (right < matrix[row].length) dfsFill(matrix, startChar, fillChar, row, right);
}

private void printMatrix(char[][] matrix) {
    for (char[] row : matrix) IO.println(String.valueOf(row));
}

private char[][] readMatrix(int rows, int cols) {
    char[][] matrix = new char[rows][cols];

    for (int r = 0; r < rows; r++) {
        matrix[r] = IO.readln().replaceAll("\\s", "").toCharArray();
    }

    return matrix;
}