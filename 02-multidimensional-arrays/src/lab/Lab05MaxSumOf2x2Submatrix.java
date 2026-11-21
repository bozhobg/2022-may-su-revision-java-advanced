void main() {
    int[] matrixDimensions = readIntArray();
    int[][] matrix = readMatrix(matrixDimensions);
    print2x2(matrix, getMax2x2MatrixIntSumLeftRowColSum(matrix));
}

private void print2x2(int[][] matrix, int[] leftRowColSum) {
    int row = leftRowColSum[0];
    int col = leftRowColSum[1];
    int sum = leftRowColSum[2];

    IO.println(matrix[row][col] + " " + matrix[row][col + 1]);
    IO.println(matrix[row + 1][col] + " " + matrix[row + 1][col + 1]);
    IO.println(sum);
}

private int[] getMax2x2MatrixIntSumLeftRowColSum(int[][] matrix) {
//    if no cell assume 0, in case of single row or column
//    any case sum of 2 is always <= than sum of 4, already marked as max (even if left col = 0)
//    read left - right and top - bottom
//    { r, c, maxSum }
    int[] leftRowColSum = new int[3];

    for (int r = 0; r < matrix.length; r++) {
        for (int c = 0; c < matrix[r].length; c++) {
            int left = matrix[r][c];
            int right = getCellValue(matrix, r, c + 1);
            int bottomLeft = getCellValue(matrix, r + 1, c);
            int bottomRight = getCellValue(matrix, r + 1, c + 1);

            int sum = left + right + bottomLeft + bottomRight;

            if (sum > leftRowColSum[2]) {
                leftRowColSum[2] = sum;
                leftRowColSum[0] = r;
                leftRowColSum[1] = c;
            }
        }
    }

    return leftRowColSum;
}

private int getCellValue(int[][] matrix, int row, int col) {
    if (row >= matrix.length || col >= matrix[row].length) return 0;
    else return matrix[row][col];
}

private int[][] readMatrix(int[] matrixDimensions) {
    int rows = matrixDimensions[0];
    int cols = matrixDimensions[1];
    int[][] matrix = new int[rows][cols];

    for (int r = 0; r < rows; r++) {
        int[] inputRow = readIntArray();

        for (int c = 0; c < cols; c++) {
            matrix[r][c] = inputRow[c];
        }
    }

    return matrix;
}

private int[] readIntArray() {
    return Arrays.stream(IO.readln().split(",\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
}