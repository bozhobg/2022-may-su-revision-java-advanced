void main() {
    printDiagonals(readMatrix());
}

private void printDiagonals(int[][] squareMatrix) {
    int sideSize = squareMatrix.length;
    int[] topLeftToBottomRight = new int[sideSize];
    int[] bottomLeftToTopRight = new int[sideSize];

    for (int r = 0, c = 0; r < sideSize && c < sideSize; r++, c++) {
        topLeftToBottomRight[r] = squareMatrix[r][c];
    }

    IO.println(formatArray(topLeftToBottomRight));

    for (int r = sideSize - 1, c = 0; r >= 0 && c < sideSize; r--, c++) {
        bottomLeftToTopRight[c] = squareMatrix[r][c];
    }

    IO.println(formatArray(bottomLeftToTopRight));
}

private String formatArray(int[] arr) {
    return Arrays.stream(arr)
            .mapToObj(String::valueOf)
            .collect(Collectors.joining(" "));
}

private int[][] readMatrix() {
    int sideSize = Integer.parseInt(IO.readln());
    int[][] squareMatrix = new int [sideSize][];

    for (int r = 0; r < sideSize; r++) {
//        matrix will always be square
        squareMatrix[r] = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    return squareMatrix;
}