void main() {
    printPositionsOfElement(readMatrix(), Integer.parseInt(IO.readln()));
}

private void printPositionsOfElement(int[][] matrix, int element) {
    boolean isFound = false;

    for (int r = 0; r < matrix.length; r++) {
        for (int c = 0; c < matrix[r].length; c++) {
            if (matrix[r][c] == element) {
                IO.println(r + " " + c);
                isFound = true;
            }
        }
    }

    if (!isFound) IO.println("not found");
}

private int[][] readMatrix() {
    int[] matrixLengths = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int[][] matrix = new int[matrixLengths[0]][matrixLengths[1]];

    for (int r = 0; r < matrix.length; r++) {
        int[] row = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
        for (int c = 0; c < matrix[r].length; c++) matrix[r][c] = row[c];
    }

    return matrix;
}