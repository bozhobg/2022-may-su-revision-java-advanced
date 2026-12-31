import utils.PathFormatters;

void main() throws IOException {
    Path inPath = Path.of(PathFormatters.EX_INPUT_PATH_FORMAT.formatted("input.txt"));

    try (BufferedReader inBR = Files.newBufferedReader(inPath)) {
//        inBR.lines().forEach(l -> IO.println(this.getLineAsciSum(l)));
        String line = inBR.readLine();

        while (line != null) {
            IO.println(getLineAsciSum(line));
            line = inBR.readLine();
        }
    } catch (IOException ioe) {
        ioe.printStackTrace();
    }
}

private int getLineAsciSum(String line) {
    int sum = 0;
    for (char c : line.toCharArray()) sum += (int) c;
    return sum;
}