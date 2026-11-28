void main() {
    String[] data = IO.readln().split(",\\s+");
    int side = Integer.parseInt(data[0]);
    String pattern = data[1];
    int[][] matrix = new int[side][side];
    switch (pattern) {
        case "A":
            fillPatternA(matrix);
            break;
        case "B":
            fillPatternB(matrix);
            break;
    }

    printMatrix(matrix);
}

private void printMatrix(int[][] matrix) {
    for (int[] ints : matrix) {
        IO.println(Arrays.stream(ints)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" ")));
    }
}

private void fillPatternB(int[][] squareMatrix) {
    int side = squareMatrix.length;
    int seq = 0;

    for (int c = 0; c < side; c++) {
        if (c % 2 == 0) for (int r = 0; r < side; r++) squareMatrix[r][c] = ++seq;
        else for (int r = side - 1; r >= 0; r--) squareMatrix[r][c] = ++seq;
    }
}

private void fillPatternA(int[][] squareMatrix) {
    int side = squareMatrix.length;
    int seq = 0;

    for (int c = 0; c < side; c++) {
        for (int r = 0; r < side; r++) squareMatrix[r][c] = ++seq;
    }
}