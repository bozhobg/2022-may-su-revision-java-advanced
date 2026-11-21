void main() {
    int rows = Integer.parseInt(IO.readln());
    int cols = Integer.parseInt(IO.readln());

    char[][] first = readMatrix(rows, cols);
    char[][] second = readMatrix(rows, cols);
    char[][] intersection = new char[rows][cols];

    intersectMatrices(first, second, intersection);
    printCharMatrix(intersection);
}

private void printCharMatrix(char[][] intersection) {
    for (int r = 0; r < intersection.length; r++) {
        for (int c = 0; c < intersection[r].length; c++) {
            IO.print(intersection[r][c]);
            if (c < intersection[r].length - 1) IO.print(" ");
        }
        IO.println();
    }
}

private void intersectMatrices(char[][] first, char[][] second, char[][] intersection) {
    for (int r = 0; r < intersection.length; r++) {
        for (int c = 0; c < intersection[r].length; c++) {
            if (first[r][c] == second[r][c]) intersection[r][c] = first[r][c];
            else intersection[r][c] = '*';
        }
    }
}

private char[][] readMatrix(int rows, int cols) {
    char[][] arr = new char[rows][cols];
    for (int r = 0; r < rows; r++) {
        int[] row = IO.readln().replaceAll("\\s+", "").chars().toArray();
        for (int c = 0; c < cols; c++) arr[r][c] = (char) row[c];
    }
    
    return arr;
}