void main() {
    int[][] matrix = fillMatrix();
//    printMatrix(matrix);

    String input = IO.readln();

    while (!"Nuke it from orbit".equals(input)) {
        int[] params = Arrays.stream(input.split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();

        if (matrix.length != 0) matrix = getMatrixWithDestroyedCells(matrix, params[0], params[1], params[2]); // whole matrix == null or of size 0
//        printMatrix(matrix);

        input = IO.readln();
    }

    printMatrix(matrix);
}

private void printMatrix(int[][] matrix) {
//    IO.println("=======");

    for (int[] row : matrix) {
        if (row != null) IO.println(Arrays.stream(row)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" ")));
    }
}

private int[][] getMatrixWithDestroyedCells(int[][] matrix, int row, int col, int rad) {
    int minRow = row - rad;
    int maxRow = row + rad;

    if (minRow >= matrix.length || maxRow < 0) return matrix;
    minRow = Math.max(0, minRow);
    maxRow = Math.min(maxRow, matrix.length - 1);

    for (int r = minRow; r <= maxRow; r++) {
        if (r != row) {
            matrix[r] = getShiftedRow(matrix[r], col, 0);
        } else {
            matrix[r] = getShiftedRow(matrix[r], col, rad);
        }
    }

    matrix = trimNullRows(matrix);

    return matrix;
}

private int[][] trimNullRows(int[][] matrix) {
    int emptyRowsCount = 0;
    for (int r = 0; r < matrix.length; r++) if (matrix[r] == null) ++emptyRowsCount;

    int[][] trimmed = new int[matrix.length - emptyRowsCount][];
    int r = 0;
    int trimmedR = 0;

    while (r < matrix.length) {
        if (matrix[r] != null) {
            trimmed[trimmedR] = matrix[r];
            trimmedR++;
        }

        r++;
    }

    return trimmed;
}

private int[] getShiftedRow(int[] rowArray, int index, int rad) {
    int minIndex = index - rad;
    int maxIndex = index + rad;

    if (minIndex >= rowArray.length || maxIndex < 0) return rowArray;

    minIndex = Math.max(0, minIndex);
    maxIndex = Math.min(rowArray.length - 1, maxIndex);

    int offset = maxIndex - minIndex + 1;

    int newArrSize = rowArray.length - offset;
    if (newArrSize <= 0) return null;

    int[] trimmed = new int[newArrSize];

    int i = 0;
    int trimmedI = 0;

    while (i < rowArray.length) {
        if (i < minIndex || i > maxIndex) {
            trimmed[trimmedI] = rowArray[i];
            trimmedI++;
        }

        i++;
    }

    return trimmed;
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