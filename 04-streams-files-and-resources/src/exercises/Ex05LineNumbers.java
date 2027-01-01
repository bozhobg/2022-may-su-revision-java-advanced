import utils.PathFormatters;

void main() {
    String inLocation = PathFormatters.EX_INPUT_PATH_FORMAT.formatted("inputLineNumbers.txt");
    String outLocation = PathFormatters.generateOutputPathAsString(this.getClass());

    try (BufferedReader inBR = Files.newBufferedReader(Path.of(inLocation));
    BufferedWriter outBW = Files.newBufferedWriter(Path.of(outLocation))) {
        String line;
        int counter = 0;

        while ((line = inBR.readLine()) != null) {
            counter++;
            outBW.write("%d. %s".formatted(counter, line));
            outBW.newLine();
        }
    } catch (IOException ioe) {
        ioe.printStackTrace();
    }
}