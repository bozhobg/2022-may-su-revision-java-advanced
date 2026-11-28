void main() {
    int side = Integer.parseInt(IO.readln());
    int[][] matrix = readSquareArr(side);
    IO.println(Math.abs(getPrimaryDiagonalSum(matrix) - getSecondaryDiagonalSum(matrix)));
}

private int getSecondaryDiagonalSum(int[][] matrix) {
    int r = matrix.length - 1;
    int c = 0;
    int sum = 0;

    while ((r >= 0 && r < matrix.length) && (c >= 0 && c < matrix[r].length)) {
        sum += matrix[r][c];
        r--;
        c++;
    }

    return sum;
}

private int getPrimaryDiagonalSum(int[][] matrix) {
    int r = 0;
    int c = 0;
    int sum = 0;

    while ((r >= 0 && r < matrix.length) && (c >= 0 && c < matrix[r].length)) {
        sum += matrix[r][c];
        r++;
        c++;
    }

    return sum;
}

private int[][] readSquareArr(int side) {
    int[][] matrix = new int[side][side];

    for (int r = 0; r < side; r++) {
        matrix[r] = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    return matrix;
}
