void main() {
    int rows = Integer.parseInt(IO.readln());
    int[][] matrix = readMatrix(rows);
    int wrongValue = getWrongValue(matrix);

    int[][] correctMatrix = getCorrectMatrix(matrix, wrongValue);
    printMatrix(correctMatrix);
}

private void printMatrix(int[][] correctMatrix) {
    for (int[] row : correctMatrix) {
        IO.println(Arrays.stream(row)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" ")));
    }
}

private int[][] getCorrectMatrix(int[][] matrix, int wrongValue) {
    int[][] correctMatrix = new int[matrix.length][];

    for (int r = 0; r < matrix.length; r++) {
        correctMatrix[r] = new int[matrix[r].length];

        for (int c = 0; c < matrix[r].length; c++) {
            if (matrix[r][c] != wrongValue) {
                correctMatrix[r][c] = matrix[r][c];
            } else {
                correctMatrix[r][c] = getSum(matrix, r, c, wrongValue);
            }
        }
    }

    return correctMatrix;
}

private int getSum(int[][] matrix, int r, int c, int wrongValue) {
    int up = 0;
    if (r - 1 >= 0 && matrix[r - 1][c] != wrongValue) up = matrix[r - 1][c];

    int down = 0;
    if (r + 1 < matrix.length && matrix[r + 1][c] != wrongValue) down = matrix[r + 1][c];

    int left = 0;
    if (c - 1 >= 0 && matrix[r][c - 1] != wrongValue) left = matrix[r][c - 1];

    int right = 0;
    if (c + 1 < matrix[r].length && matrix[r][c + 1] != wrongValue) right = matrix[r][c + 1];

    return up + down + left + right;
}

private int getWrongValue(int[][] matrix) {
    int[] coordinates = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();

    return matrix[coordinates[0]][coordinates[1]];
}

private int[][] readMatrix(int rows) {
    int[][] matrix = new int[rows][];

    for (int r = 0; r < rows; r++) {
        matrix[r] = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    return matrix;
}