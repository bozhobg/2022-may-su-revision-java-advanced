import utils.PathFormatters;

void main() {
    final String outPath = PathFormatters.generateOutputPathAsString(this.getClass()) + ".txt";
    final String inPath = PathFormatters.EX_INPUT_PATH_FORMAT.formatted("input.txt");
    final String outputFormatter = """
            Vowels: %d
            Consonants: %d
            Punctuation: %d""";

    long consonantCount = 0;
    long vowelCount = 0;
    long punctuationCount = 0;

    try (BufferedReader inBR = Files.newBufferedReader(Path.of(inPath)); PrintWriter outPW = new PrintWriter(outPath)) {
        int read;

        while ((read = inBR.read()) != -1) {
            char asChar = (char) read;

            switch (asChar) {
                case 'a', 'e', 'i', 'o', 'u':
                    vowelCount++;
                    break;
                case '!', ',', '.', '?':
                    punctuationCount++;
                    break;
                default:
                    if (!Character.isWhitespace(asChar)) consonantCount++;
                    break;
            }
        }

        outPW.write(outputFormatter.formatted(vowelCount, consonantCount, punctuationCount));

    } catch (IOException ioe) {
        ioe.printStackTrace();
    }
}