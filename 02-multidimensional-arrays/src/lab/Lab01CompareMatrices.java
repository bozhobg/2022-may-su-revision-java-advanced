void main() {

    int[][] firstArray = read2DArray(createEmpty2DArray());
    int[][] secondArray = read2DArray(createEmpty2DArray());

    IO.println(are2DArraysContentsEqual(firstArray, secondArray) ? "equal" : "not equal");
}

private boolean are2DArraysContentsEqual(int[][] firstArray, int[][] secondArray) {
    if (firstArray.length != secondArray.length) return false;

    for (int r = 0; r < firstArray.length; r++) {
        if (firstArray[r].length != secondArray[r].length) return false;

        for (int c = 0; c < secondArray.length; c++) if (firstArray[r][c] != secondArray[r][c]) return false;
    }

    return true;
}

private int[][] read2DArray(int[][] array) {

    for (int r = 0; r < array.length; r++) {
        int[] row = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int c = 0; c < array[r].length; c++) array[r][c] = row[c];
    }

    return array;
}

private int[][] createEmpty2DArray() {
    int[] arrayData = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();

    return new int[arrayData[0]][arrayData[1]];
}