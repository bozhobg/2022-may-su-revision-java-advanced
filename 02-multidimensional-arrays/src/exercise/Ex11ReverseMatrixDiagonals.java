void main() {
    int[] dims = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int[][] matrix = readMatrix(dims);
    printReverseDiagonals(matrix);
}

private void printReverseDiagonals(int[][] matrix) {
    int lastRow = matrix.length - 1;
    int lastCol = matrix[0].length - 1;

    for (int b = lastCol; b >= 0; b--) {
        List<String> diagonal = new ArrayList<>();

        for (int c = b, r = lastRow; c <= lastCol && r >= 0; r--, c++) {
            diagonal.add(String.valueOf(matrix[r][c]));
        }

        IO.println(String.join(" ", diagonal));
    }

    for (int l = lastRow - 1; l >= 0; l--) {
        List<String> diagonal = new ArrayList<>();

        for (int r = l, c = 0; r >= 0 && c <= lastCol; r--, c++) {
            diagonal.add(String.valueOf(matrix[r][c]));
        }

        IO.println(String.join(" ", diagonal));
    }
}

private int[][] readMatrix(int[] dims) {
    int rows = dims[0];
    int cols = dims[1];
    int[][] matrix = new int[rows][cols];

    for (int r = 0; r < rows; r++) {
        matrix[r] = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    return matrix;
}