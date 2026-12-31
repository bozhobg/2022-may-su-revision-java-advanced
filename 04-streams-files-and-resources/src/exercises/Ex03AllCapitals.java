import utils.PathFormatters;

void main() {
    Path inPath = Path.of(PathFormatters.EX_INPUT_PATH_FORMAT.formatted("input.txt"));
    File outFile = new File(PathFormatters.generateOutputPathAsString(this.getClass()) + ".txt");

    try (BufferedReader inBR = Files.newBufferedReader(inPath);
         PrintWriter outPW = new PrintWriter(outFile)
    ) {
        int read = inBR.read();

        while (read != -1) {
            outPW.write(Character.toUpperCase(read));
            read = inBR.read();
        }
    } catch (IOException ioe) {
        ioe.printStackTrace();
    }
}