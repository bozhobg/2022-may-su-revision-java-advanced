import utils.OutputPathGenerator;

void main() {
    final int INPUT_POSTFIX = 2;
    final String INPUT_PATH = "src/inputs/input" + INPUT_POSTFIX + ".txt";
//    TODO: Research Generics upper and lower bound?
    final String OUTPUT_PATH = OutputPathGenerator.getOutputPathAsString(this.getClass(), INPUT_POSTFIX);

    List<Character> chars = List.of(',', '.', '!', '?');

    try (
            FileInputStream fis = new FileInputStream(INPUT_PATH);
            FileOutputStream fos = new FileOutputStream(OUTPUT_PATH);
    ) {
        int readByte = fis.read();

        while (readByte != -1) {
            if (!chars.contains((char) readByte)) fos.write((char) readByte);

            readByte = fis.read();
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}