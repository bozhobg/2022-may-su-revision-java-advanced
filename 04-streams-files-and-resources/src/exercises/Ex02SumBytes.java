import utils.PathFormatters;

void main() {
    long sum = 0;

    try (BufferedReader inBR = Files.newBufferedReader(
            Path.of(PathFormatters.EX_INPUT_PATH_FORMAT.formatted("input.txt")))) {
        int readChar;
        while ((readChar = inBR.read()) != -1) {
//            eliminating new lines
            if (readChar != 13 && readChar != 10) sum += readChar;
        }
    } catch (IOException ioe) {
        ioe.printStackTrace();
    }

    IO.println(sum);
}