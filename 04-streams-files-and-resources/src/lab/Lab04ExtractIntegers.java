import utils.PathFormatters;

void main() throws FileNotFoundException {
    final int POSTFIX = 1;
    final String INPUT_PATH = PathFormatters.LAB_INPUT_PATH_FORMAT.formatted(POSTFIX);
    final String OUTPUT_PATH = PathFormatters.generateOutputPathAsString(this.getClass(), POSTFIX);

    Scanner scanner = new Scanner(new FileInputStream(INPUT_PATH));
    PrintWriter out = new PrintWriter(new FileOutputStream(OUTPUT_PATH));

    while (scanner.hasNext()) {
        if (scanner.hasNextInt()) {
            out.println(scanner.nextInt());
        }

        scanner.next();
    }

    out.close();
}