void main() {
    int[][] matrix = fillMatrix();
//    printMatrix(matrix);

    String input = IO.readln();

    while (!"Nuke it from orbit".equals(input)) {
        int[] params = Arrays.stream(input.split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();

        markDeletedCells(matrix, params[0], params[1], params[2]);
        matrix = getMatrixWithShiftedEmptyRows(matrix);
        printMatrix(matrix);

        input = IO.readln();
    }
}

private int[][] getMatrixWithShiftedEmptyRows(int[][] matrix) {
    // delete empty rows
    int cleanedRows = 0;

    for (int[] row : matrix) if (row[0] != 0) cleanedRows++;

    int[][] cleaned = new int[cleanedRows][];

    int r = 0;
    int cleanedR = 0;

    while (r < matrix.length) {
        if (matrix[r][0] != 0) {
            cleaned[cleanedR] = matrix[r];
            cleanedR++;
        }

        r++;
    }

    return cleaned;
}

private void printMatrix(int[][] matrix) {
//    IO.println("=======");

    for (int[] row : matrix) {
        IO.println(Arrays.stream(row)
                .filter(e -> e != 0)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" ")));
    }
}

private void markDeletedCells(int[][] matrix, int row, int col, int rad) {
//    marking deleted cells with 0

    int minRow = row - rad;
    int maxRow = row + rad;

    if (minRow >= matrix.length || maxRow < 0) return;

    minRow = Math.max(0, minRow);
    maxRow = Math.min(maxRow, matrix.length - 1);

    for (int r = minRow; r <= maxRow; r++) {
        if (r == row) {
            int minCol = col - rad;
            int maxCol = col + rad;

            if (minCol > matrix[r].length || maxCol < 0) continue;

            minCol = Math.max(0, minCol);
            maxCol = Math.min(matrix[r].length - 1, maxCol);

            for (int c = minCol; c <= maxCol; c++) matrix[r][c] = 0;

            shiftCellsLeft(matrix, r, minCol, maxCol);

        } else if (col >= 0 && col < matrix[r].length && matrix[r][col] != 0) {
            matrix[r][col] = 0;
            shiftCellsLeft(matrix, r, col, col);
        }
    }
}

private void shiftCellsLeft(int[][] matrix, int row, int minCol, int maxCol) {
    int offset = maxCol - minCol + 1;

    for (int c = maxCol + 1; c < matrix[row].length; c++) {
        matrix[row][c - offset] = matrix[row][c];
        matrix[row][c] = 0;
    }
}

private void shiftOneCellLeft(int[][] matrix, int row, int col) {
//    TODO:
    for (int c = col + 1; c < matrix[row].length; c++) {
        int value = matrix[row][c];
        matrix[row][c - 1] = value;
        matrix[row][c] = 0;
    }
}

private int[][] fillMatrix() {
    int[] dims = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int[][] matrix = new int[dims[0]][dims[1]];
    int seq = 0;

    for (int r = 0; r < matrix.length; r++) {
        for (int c = 0; c < matrix[r].length; c++) matrix[r][c] = ++seq;
    }

    return matrix;
}