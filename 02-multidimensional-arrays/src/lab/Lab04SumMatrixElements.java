void main() {
    int[] matrixDimensions = parseInputLineArray();
    int[][] matrix = new int[matrixDimensions[0]][matrixDimensions[1]];
    fillMatrixRows(matrix);
    printMatrixRowsAndMaxColsCountAndElementsSum(matrix);
}

private void printMatrixRowsAndMaxColsCountAndElementsSum(int[][] matrix) {

    IO.println(matrix.length); // row count fixed, visible count
    int maxCols = 0; // may vary in lengths
    int sum = 0;

    for (int r = 0; r < matrix.length; r++) {
        int rowLength = matrix[r].length;
        if (rowLength > maxCols) maxCols = rowLength;

        for (int c = 0; c < rowLength; c++) sum += matrix[r][c];
    }

    IO.println(maxCols);
    IO.println(sum);
}

private void fillMatrixRows(int[][] matrix) {
    for (int r = 0; r < matrix.length; r++) matrix[r] = parseInputLineArray();
}

private int[] parseInputLineArray() {
    return Arrays.stream(IO.readln().split(",\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();

}