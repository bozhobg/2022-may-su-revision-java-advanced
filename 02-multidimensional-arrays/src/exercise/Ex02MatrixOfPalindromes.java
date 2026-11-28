void main() {
    int[] dim = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int rows = dim[0];
    int cols = dim[1];
    char[][][] matrix = new char[rows][cols][3];

    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            matrix[r][c][0] = matrix[r][c][2] = (char) ('a' + r);
            matrix[r][c][1] = (char) ('a' + r + c);
        }
    }

    printArray(matrix);
}

private void printArray(char[][][] matrix) {
    for (char[][] chars : matrix) {
        IO.println(Arrays.stream(chars)
                .map(String::new)
                .collect(Collectors.joining(" ")));
    }
}