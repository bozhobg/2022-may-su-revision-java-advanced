void main() {
    int[] dims = Arrays.stream(IO.readln().split("\\s+")).mapToInt(Integer::parseInt).toArray();
    boolean[][] isParked = new boolean[dims[0]][dims[1]];

    String input = IO.readln();

    while (!"stop".equals(input)) {
        int[] params = Arrays.stream(input.split("\\s+")).mapToInt(Integer::parseInt).toArray();

        int entryRow = params[0];
        int row = params[1];
        int col = params[2];

        int parkingCol = findSpot(isParked, row, col);
//        isParked[row][parkingCol] = true;

        IO.println(parkingCol != 0
                ? calculateDistance(entryRow, row, parkingCol)
                : String.format("Row %d full", row)
        );

        input = IO.readln();
    }
}

private int calculateDistance(int entryRow, int row, int parkingCol) {

    return Math.abs(entryRow - row) + 1 + parkingCol;
}

private int findSpot(boolean[][] isParked, int row, int col) {

    if (!isParked[row][col]) return col;

    int maxRight = isParked[row].length - 1 - col;
    int maxLeft = col - 1;
    int max = Math.max(maxRight, maxLeft);

    for (int offset = 1; offset <= max; offset++) {
        int left = col - offset;
        int right = col + offset;
        boolean isLeftNotAvailable = left < 1 || isParked[row][left];
        boolean isRightNotAvailable = right >= isParked[row].length || isParked[row][right];

        if (!isLeftNotAvailable) {
            isParked[row][left] = true;
            return left;
        } else if (!isRightNotAvailable) {
            isParked[row][right] = true;
            return right;
        }
    }

    return 0;
}

private void printBooleanMatrix (boolean[][] matrix) {
    for (int r = 0; r < matrix.length; r++) {

    }
}