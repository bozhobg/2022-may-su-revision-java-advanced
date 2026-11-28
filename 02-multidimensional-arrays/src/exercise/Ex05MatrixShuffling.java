void main() {
    int[] dims = Arrays.stream(IO.readln().split("\\s+"))
            .mapToInt(Integer::parseInt)
            .toArray();
    String[][] matrix = readArr(dims[0], dims[1]);

    String input = IO.readln();

    while (!"END".equals(input)) {
        String[] command = input.split("\\s+");

        if (swapCellValues(command, matrix)) printMatrix(matrix);
        else IO.println("Invalid input!");

        input = IO.readln();
    }
}

private void printMatrix(String[][] matrix) {
    for (String[] row : matrix) IO.println(String.join(" ", row));
}

private boolean swapCellValues(String[] command, String[][] matrix) {
    if (!validateCommandAndArgLength(command, matrix)) return false;

    try {
        int rowA = Integer.parseInt(command[1]);
        int colA = Integer.parseInt(command[2]);
        int rowB = Integer.parseInt(command[3]);
        int colB = Integer.parseInt(command[4]);

        String A = matrix[rowA][colA];
        String B = matrix[rowB][colB];
        matrix[rowA][colA] = B;
        matrix[rowB][colB] = A;

    } catch (NumberFormatException | ArrayIndexOutOfBoundsException exc) {
        return false;
    }

    return true;
}

private boolean validateCommandAndArgLength(String[] command, String[][] matrix) {
    if (!"swap".equals(command[0])) return false;
    if (command.length != 5) return false;

    return true;
}

private String[][] readArr(int rows, int cols) {
    String[][] arr = new String[rows][cols];

    for (int r = 0; r < rows; r++) {
        String[] row = IO.readln().split("\\s+");
        for (int c = 0; c < cols; c++) arr[r][c] = row[c];
    }

    return arr;
}