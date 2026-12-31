import utils.PathFormatters;

void main() {
    final int POSTFIX = 1;
    final String INPUT_PATH = PathFormatters.LAB_INPUT_PATH_FORMAT.formatted(POSTFIX);
    final String OUTPUT_PATH = PathFormatters.generateOutputPathAsString(this.getClass(), POSTFIX);

    try (BufferedReader bufferedReader = new BufferedReader(new FileReader(INPUT_PATH));
         PrintWriter printWriter = new PrintWriter(new FileWriter(OUTPUT_PATH))
    ) {
        int counter = 1;
        String line = bufferedReader.readLine();

        while (line != null) {
            if (counter % 3 == 0) printWriter.println(line);

            line = bufferedReader.readLine();
            counter++;
        }
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    } catch (IOException e) {
        e.printStackTrace();
    }
}