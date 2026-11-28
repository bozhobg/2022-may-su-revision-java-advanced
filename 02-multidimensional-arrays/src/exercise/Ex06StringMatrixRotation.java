void main() {
    int degrees = parseCommand(IO.readln());

    char[][] matrix = readMatrixWithPadding();

    switch (degrees % 360) {
        case 0:
            print0Rotation(matrix);
            break;
        case 90:
            print90Rotation(matrix);
            break;

        case 180:
            print180Rotation(matrix);
            break;

        case 270:
            print270Rotation(matrix);
            break;
    }
}

private int parseCommand(String command) {
    String regex = "^Rotate\\((?<degrees>\\d+)\\)$";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(command);
    matcher.find();

    return Integer.parseInt(matcher.group("degrees"));
}

private void print0Rotation(char[][] matrix) {
    for (int r = 0; r < matrix.length; r++) IO.println(String.valueOf(matrix[r]));
}

private void print270Rotation(char[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;

    for (int c = cols - 1; c >= 0; c--) {
        for (int r = 0; r < rows; r++) IO.print(matrix[r][c]);
        IO.println();
    }
}

private void print180Rotation(char[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;

    for (int r = rows - 1; r >= 0; r--) {
        for (int c = cols - 1; c >= 0; c--) IO.print(matrix[r][c]);
        IO.println();
    }
}

private void print90Rotation(char[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;
    StringBuilder sb = new StringBuilder();

    for (int c = 0; c < cols; c++) {
        for (int r = rows - 1; r >= 0; r--) sb.append(matrix[r][c]);

        IO.println(sb);
        sb = new StringBuilder();
    }
}

private char[][] readMatrixWithPadding() {
    String input = IO.readln();
    int maxLength = 0;
    List<String> inputs = new ArrayList<>();

    while (!"END".equals(input)) {
        if (maxLength < input.length()) maxLength = input.length();
        inputs.add(input);
        input = IO.readln();
    }

    char[][] matrix = new char[inputs.size()][maxLength];

    for (int r = 0; r < matrix.length; r++) {
        String line = inputs.get(r);
        for (int c = 0; c < maxLength; c++) {
            if (c < line.length()) matrix[r][c] = line.charAt(c);
            else matrix[r][c] = ' ';
        }
    }

    return matrix;
}