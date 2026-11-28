void main() {
    int[] dims = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int[][] matrix = readMatrix(dims[0], dims[1]);
    IO.println(findMax3x3Sum(matrix));
}

private int findMax3x3Sum(int[][] matrix) {
    int maxSum = 0;

    for (int r = 1; r < matrix.length - 1; r++) {
        for (int c = 1; c < matrix[r].length - 1; c++) {
            int sum =
                    matrix[r -1][c - 1] + matrix[r - 1][c] + matrix[r - 1][c + 1] +
                    matrix[r][c - 1] + matrix[r][c] + matrix[r][c + 1] +
                    matrix[r + 1][c - 1] + matrix[r + 1][c] + matrix[r + 1][c + 1];
            if (sum > maxSum) maxSum = sum;
        }
    }

    return maxSum;
}

private int[][] readMatrix(int rows, int cols) {
    int[][] matrix = new int[rows][cols];

    for (int r = 0; r < rows; r++ ) {
        int[] input = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int c = 0; c < cols; c++) matrix[r][c] = input[c];
    }

    return matrix;
}